
package expense;

public class Expense {

    private String date;
    private String category;
    private String description;
    private double amount;
    private String type;

    public Expense(String date, String category,
                   String description, double amount,
                   String type) {
        this.date = date;
        this.category = category;
        this.description = description;
        this.amount = amount;
        this.type = type;
    }

    public String getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }
}