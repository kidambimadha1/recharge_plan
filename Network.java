import java.io.*;
import java.util.*;

public class Network {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to Mobile Recharge System ===");
        System.out.println("Select your network:");
        System.out.println("1. Airtel");
        System.out.println("2. Jio");
        System.out.println("3. VI");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        String filePath = "";
        switch (choice) {
            case 1:
                filePath = "E:\\Project\\recharge plan\\Airtelpre.txt";
                break;
            case 2:
                filePath = "E:\\Project\\recharge plan\\Jiopre.txt";
                break;
            case 3:
                filePath = "E:\\Project\\recharge plan\\Vipre.txt";
                break;
            default:
                System.out.println("Invalid choice! Exiting...");
                System.exit(0);
        }

        System.out.println("\n=== Available Plans ===");
        List<String> plans = readPlansFromFile(filePath);

        if (plans.isEmpty()) {
            System.out.println("No plans found!");
            return;
        }

        for (int i = 0; i < plans.size(); i++) {
            System.out.println(plans.get(i));
            System.out.println("-------------------------------------------------");
        }

        System.out.print("\nEnter the plan number you want to recharge: ");
        int planChoice = sc.nextInt();

        if (planChoice > 0 && planChoice <= plans.size()) {
            System.out.println("\nRecharge Successful!");
            System.out.println("You have selected:\n" + plans.get(planChoice - 1));
        } else {
            System.out.println("Invalid plan number. Try again.");
        }

        sc.close();
    }

    // ✅ Modified to group multiple lines into one plan
    public static List<String> readPlansFromFile(String filePath) {
        List<String> plans = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            StringBuilder plan = new StringBuilder();

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; // skip blank lines
                }

                // Detect start of a new plan
                if (line.matches("^\\d+\\).*")) {
                    // Save the previous plan if it exists
                    if (plan.length() > 0) {
                        plans.add(plan.toString().trim());
                        plan.setLength(0);
                    }
                }

                plan.append(line).append("\n");
            }

            // Add the last plan
            if (plan.length() > 0) {
                plans.add(plan.toString().trim());
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return plans;
    }
}
