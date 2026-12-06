
package expense;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private String fileName = "expenses.txt";

    public void saveExpenses(List<Expense> expenses) {
        try (PrintWriter writer =
                new PrintWriter(new FileWriter(fileName))) {

            for (Expense e : expenses) {
                writer.println(
                    e.getDate() + "," +
                    e.getCategory() + "," +
                    e.getDescription() + "," +
                    e.getAmount() + "," +
                    e.getType()
                );
            }

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    public List<Expense> loadExpenses() {
        List<Expense> expenses = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 5) {
                    Expense expense = new Expense(
                        data[0],
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]),
                        data[4]
                    );

                    expenses.add(expense);
                }
            }

        } catch (IOException e) {
            System.out.println("No previous data found.");
        }

        return expenses;
    }
}