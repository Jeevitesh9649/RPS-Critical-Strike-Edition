public class Player {
    private final String name;
    private int wins = 0;
    private int losses = 0;
    private int streak = 0;
    private boolean shield = true;

    public Player(String name) {
        this.name = name;
    }

    public void winRound() {
        wins++;
        streak++;
    }

    public void loseRound() {
        if (shield) {
            System.out.println("🛡 Shield activated! Loss blocked.");
            shield = false;
            return;
        }
        losses++;
        streak = 0;
    }

    public String getName() { return name; }
    public int getWins() { return wins; }
    public int getLosses() { return losses; }
    public int getStreak() { return streak; }
}
