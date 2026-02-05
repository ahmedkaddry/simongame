import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimonGame extends JFrame implements ActionListener {

    private final SimonButton[] buttons = new SimonButton[4];
    private final Sequence sequence = new Sequence();

    private int inputIndex = 0;
    private boolean acceptingInput = false;
    private final JLabel infoLabel = new JLabel("Press Start", SwingConstants.CENTER);
    private final JButton startButton = new JButton("Start");

    public SimonGame() {
        super("Simon Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2));
        buttons[0] = new SimonButton(0, Color.GREEN.darker(), Color.GREEN);
        buttons[1] = new SimonButton(1, Color.RED.darker(), Color.RED);
        buttons[2] = new SimonButton(2, Color.YELLOW.darker(), Color.YELLOW);
        buttons[3] = new SimonButton(3, Color.BLUE.darker(), Color.BLUE);

        for (SimonButton b : buttons) {
            b.addActionListener(this);
            buttonPanel.add(b);
        }

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(infoLabel, BorderLayout.CENTER);
        topPanel.add(startButton, BorderLayout.EAST);
        infoLabel.setFont(infoLabel.getFont().deriveFont(Font.BOLD, 18f));

        startButton.addActionListener(e -> startGame());

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }

    private void startGame() {
        sequence.reset();
        sequence.makeNext();
        infoLabel.setText("Watch the sequence");
        playSequence();
    }

    private void playSequence() {
        acceptingInput = false;
        inputIndex = 0;

        java.util.List<Integer> seq = sequence.getAll();
        final int[] i = {0};

        Timer timer = new Timer(700, null);
        timer.addActionListener(e -> {
            if (i[0] < seq.size()) {
                int id = seq.get(i[0]);
                buttons[id].flash();
                i[0]++;
            } else {
                timer.stop();
                infoLabel.setText("Your turn");
                acceptingInput = true;
            }
        });
        timer.setInitialDelay(500);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!acceptingInput) return;

        SimonButton clicked = (SimonButton) e.getSource();
        int id = clicked.getId();
        clicked.flash();

        if (id == sequence.get(inputIndex)) {
            inputIndex++;
            if (inputIndex == sequence.size()) {
                acceptingInput = false;
                infoLabel.setText("Good! Next round");
                sequence.makeNext();
                Timer t = new Timer(800, ev -> playSequence());
                t.setRepeats(false);
                t.start();
            }
        } else {
            acceptingInput = false;
            infoLabel.setText("Wrong! Score: " + (sequence.size() - 1));
        }
    }
}
