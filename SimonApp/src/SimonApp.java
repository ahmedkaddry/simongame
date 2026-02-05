public class SimonApp {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            SimonGame game = new SimonGame();
            game.setVisible(true);
        });
    }
}
