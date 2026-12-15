
import java.util.*;

public class player {

    public static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must match");
        }

        Integer[] indexes = new Integer[players.length];

        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, (a, b) -> {

            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }

            return players[a].compareToIgnoreCase(players[b]);
        });

        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
        }

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"John", "alice", "Bob", "David"};
        int[] scores = {80, 95, 80, 95};

        rankPlayers(players, scores);

        System.out.println(Arrays.toString(players));
        System.out.println(Arrays.toString(scores));
    }
}
