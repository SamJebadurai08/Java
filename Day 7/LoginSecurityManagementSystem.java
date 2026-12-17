class User {
    String username;
    int loginAttempts;
    boolean locked;

    static final int MAX_ATTEMPTS = 3;

    static {
        System.out.println("Security policy loaded. Maximum attempts: "
                + MAX_ATTEMPTS);
    }

    User(String username) {
        this.username = username;
        this.loginAttempts = 0;
        this.locked = false;
    }

    void login(boolean correctPassword) {
        if (locked) {
            System.out.println(username + ": Account is locked.");
            return;
        }

        if (correctPassword) {
            loginAttempts = 0;
            System.out.println(username + ": Login successful.");
        } else {
            loginAttempts++;
            System.out.println(username + ": Incorrect password. Attempts: "
                    + loginAttempts);

            if (loginAttempts >= MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + ": Account locked.");
            }
        }
    }

    static boolean canAttemptLogin(User user) {
        return !user.locked && user.loginAttempts < MAX_ATTEMPTS;
    }
}

public class LoginSecurityManagementSystem {
    public static void main(String[] args) {
        User u1 = new User("arun");
        User u2 = new User("bala");
        User u3 = new User("chitra");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        System.out.println("Can bala try again? " + User.canAttemptLogin(u2));
        u2.login(false);
        System.out.println("Can bala try again? " + User.canAttemptLogin(u2));

        u3.login(false);
        u3.login(true);
    }
}