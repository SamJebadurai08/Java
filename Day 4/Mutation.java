
import java.util.*;

public class Mutation {

    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {
            "Manager", "Developer", "Tester"
        };

        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println(Arrays.toString(roster));

        // Modify list element
        list.set(1, "ADMIN");

        System.out.println(list);
        System.out.println(Arrays.toString(roster));

        // Try adding a new element
        try {
            list.add("WORKER");
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements!");
        }
    }
}
