
public class Expense {
    private String name;
    private double amount;
    private String category;

    /**
     * Constructor for Expense
     * 
     * @param name     The name/description of the expense
     * @param amount   The expense amount
     * @param category The category of the expense
     */
    public Expense(String name, double amount, String category) {
        this.name = name;
        this.amount = amount;
        this.category = category;
    }

    // Getters
    /**
     * @return The name of the expense
     */
    public String getName() {
        return name;
    }

    /**
     * @return The amount of the expense
     */
    public double getAmount() {
        return amount;
    }

    /**
     * @return The category of the expense
     */
    public String getCategory() {
        return category;
    }

    // Setters
    /**
     * @param name The new name for the expense
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @param amount The new amount for the expense
     */
    public void setAmount(double amount) {
        this.amount = amount;
    }

    /**
     * @param category The new category for the expense
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * String representation of the Expense object
     * 
     * @return Formatted expense string
     */
    @Override
    public String toString() {
        return String.format("[%s] %s: $%.2f", category, name, amount);
    }
}
