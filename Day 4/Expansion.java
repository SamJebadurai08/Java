
import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

public class Expansion {

    public static Event[] growQueue(
            Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller"
            );
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] events = {
            new Event("Login"),
            new Event("Payment"),
            new Event("Logout")
        };

        Event[] newEvents = growQueue(events, 5);

        System.out.println(Arrays.toString(newEvents));
        System.out.println(newEvents.length);
    }
}
