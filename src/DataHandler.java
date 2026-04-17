import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * handles file I/O operations for saving and loading expense data.
 */
public class DataHandler {
    private static final String DATA_FILE = "data/expenses.txt";
    private static final String SUMMARY_FILE = "data/summary.txt";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Save expenses list to file
     * 
     * @param expenses List of expenses to save
     */
    public static void saveExpenses(List<Expense> expenses) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            for (Expense expense : expenses) {
                writer.println(String.format("%s|%.2f|%s", expense.getName(), expense.getAmount(), expense.getCategory()));
            }
            System.out.println("Expenses saved successfully!");
        } catch (IOException e) {
            System.err.println("Error saving expenses: " + e.getMessage());
        }
    }

    /**
     * Load expenses from file
     * 
     * @return List of loaded expenses
     */
    public static List<Expense> loadExpenses() {
        List<Expense> expenses = new ArrayList<>();
        File file = new File(DATA_FILE);

        if (!file.exists()) {
            System.out.println("No existing expense file found. Starting fresh.");
            return expenses;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String name = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    String category = parts[2];
                    expenses.add(new Expense(name, amount, category));
                }
            }
            System.out.println("Expenses loaded successfully!");
        } catch (IOException e) {
            System.err.println("Error loading expenses: " + e.getMessage());
        }
        return expenses;
    }

    /**
     * Export a summary report to file
     * 
     * @param expenses List of expenses
     * @param total    Total amount spent
     * @param budget   Budget limit
     */
    public static void exportReport(List<Expense> expenses, double total, double budget) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SUMMARY_FILE))) {
            writer.println("=== SmartWallet Budget Report ===");
            writer.println("Generated: " + LocalDateTime.now().format(formatter));
            writer.println("=================================\n");

            writer.println("EXPENSE DETAILS:");
            writer.println("---------------------------------");
            for (Expense expense : expenses) {
                writer.println(expense.toString());
            }

            writer.println("\n=================================");
            writer.println(String.format("Total Expenses: $%.2f", total));
            writer.println(String.format("Budget Limit: $%.2f", budget));
            writer.println(String.format("Remaining: $%.2f", budget - total));
            writer.println(String.format("Spending Percentage: %.1f%%", (total / budget) * 100));
            
            if (total <= budget * 0.5) {
                writer.println("Status: Excellent - Under 50% of budget");
            } else if (total <= budget * 0.8) {
                writer.println("Status: Good - Under 80% of budget");
            } else if (total <= budget) {
                writer.println("Status: Warning - Approaching limit");
            } else {
                writer.println("Status: Critical - Budget exceeded!");
            }
            writer.println("=================================");

            System.out.println("Report exported successfully to " + SUMMARY_FILE);
        } catch (IOException e) {
            System.err.println("Error exporting report: " + e.getMessage());
        }
    }
}
