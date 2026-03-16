import java.util.*;

public class UsernameChecker {

    // username -> userId
    private HashMap<String, Integer> usernames;

    // username -> attempt frequency
    private HashMap<String, Integer> attemptFrequency;

    public UsernameChecker() {
        usernames = new HashMap<>();
        attemptFrequency = new HashMap<>();
    }

    // Register username
    public boolean register(String username, int userId) {

        if (usernames.containsKey(username)) {
            System.out.println(username + " already exists!");
            return false;
        }

        usernames.put(username, userId);
        return true;
    }

    // Check availability (O(1))
    public boolean checkAvailability(String username) {

        // Track attempt frequency
        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        return !usernames.containsKey(username);
    }

    // Suggest alternative usernames
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        // Append numbers
        for (int i = 1; i <= 5; i++) {

            String newUsername = username + i;

            if (!usernames.containsKey(newUsername)) {
                suggestions.add(newUsername);
            }
        }

        // Replace underscore with dot
        if (username.contains("_")) {

            String alt = username.replace("_", ".");

            if (!usernames.containsKey(alt)) {
                suggestions.add(alt);
            }
        }

        // Add year
        String alt2 = username + "2026";

        if (!usernames.containsKey(alt2)) {
            suggestions.add(alt2);
        }

        return suggestions;
    }

    // Get most attempted username
    public String getMostAttempted() {

        String maxUser = null;
        int max = 0;

        for (String user : attemptFrequency.keySet()) {

            if (attemptFrequency.get(user) > max) {
                max = attemptFrequency.get(user);
                maxUser = user;
            }
        }

        return maxUser + " (" + max + " attempts)";
    }

    // Main method
    public static void main(String[] args) {

        UsernameChecker checker = new UsernameChecker();

        // Existing users
        checker.register("john_doe", 101);
        checker.register("admin", 102);
        checker.register("alex", 103);

        // Check username
        String username = "john_doe";

        boolean available = checker.checkAvailability(username);

        System.out.println("checkAvailability(\"" + username + "\") → " + available);

        if (!available) {
            System.out.println("Suggestions: " + checker.suggestAlternatives(username));
        }

        // Check another username
        String username2 = "jane_smith";

        boolean available2 = checker.checkAvailability(username2);

        System.out.println("checkAvailability(\"" + username2 + "\") → " + available2);

        // Simulate attempts
        checker.checkAvailability("admin");
        checker.checkAvailability("admin");
        checker.checkAvailability("admin");

        // Most attempted username
        System.out.println("getMostAttempted() → " + checker.getMostAttempted());
    }
}