import java.io.*;
import java.util.*;

public class LeaderBoard {
    private final String FILE = "leaderboard.txt";

    public void saveScore(Player player) {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(player.getName() + "," + player.getWins() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving leaderboard.");
        }
    }

    public void displayTopScores() {
        System.out.println("\n🏆 Leaderboard:");
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            List<String[]> scores = new ArrayList<>();
            while ((line = br.readLine()) != null) {
                scores.add(line.split(","));
            }
            scores.sort((a, b) -> Integer.parseInt(b[1]) - Integer.parseInt(a[1]));
            scores.stream().limit(5).forEach(s ->
                    System.out.println(s[0] + " - Wins: " + s[1]));
        } catch (IOException e) {
            System.out.println("No leaderboard data yet.");
        }
    }
}
