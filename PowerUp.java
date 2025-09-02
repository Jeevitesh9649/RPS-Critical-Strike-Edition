public class PowerUp {
    public static void applyPowerUps(Player player) {
        if (player.getStreak() == 3) {
            System.out.println("⚡ Critical Strike Activated: Next round auto-win!");
        }
    }
}
