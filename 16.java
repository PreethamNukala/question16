import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;

public class LogAnalysis {

    public static void main(String[] args) throws Exception {

        BufferedReader reader = new BufferedReader(new FileReader("logs.txt"));

        HashMap<String, Integer> userCount = new HashMap<>();
        HashMap<String, Integer> actionCount = new HashMap<>();

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            String user = parts[1].trim();
            String action = parts[2].trim();

            userCount.put(user, userCount.getOrDefault(user, 0) + 1);
            actionCount.put(action, actionCount.getOrDefault(action, 0) + 1);
        }

        String mostActiveUser = "";
        int maxUser = 0;

        for (String user : userCount.keySet()) {
            if (userCount.get(user) > maxUser) {
                maxUser = userCount.get(user);
                mostActiveUser = user;
            }
        }

        String mostCommonAction = "";
        int maxAction = 0;

        for (String action : actionCount.keySet()) {
            if (actionCount.get(action) > maxAction) {
                maxAction = actionCount.get(action);
                mostCommonAction = action;
            }
        }

        System.out.println("Most Active User: " + mostActiveUser);
        System.out.println("Most Common Action: " + mostCommonAction);
    }
}