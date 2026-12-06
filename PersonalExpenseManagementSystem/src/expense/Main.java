
package expense;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExpenseManager manager = new ExpenseManager();
        FileManager fileManager = new FileManager();

        manager.setExpenses(fileManager.loadExpenses());

        int choice;

        do {
            System.out.println("\n===== Personal Expense Management System =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View All Records");
            System.out.println("4. View Balance");
            System.out.println("5. Delete Record");
            System.out.println("6. Save Data");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                case 2:
                    String type = (choice == 1) ? "Income" : "Expense";

                    System.out.print("Enter date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    if (amount <= 0) {
                        System.out.println("Amount must be positive.");
                        break;
                    }

                    Expense e = new Expense(
                        date, category, description, amount, type
                    );

                    manager.addExpense(e);
                    break;

                case 3:
                    manager.showExpenses();
                    break;

                case 4:
                    double income = manager.getTotalIncome();
                    double expense = manager.getTotalExpense();

                    System.out.println("Total Income: " + income);
                    System.out.println("Total Expense: " + expense);
                    System.out.println("Balance: " + (income - expense));
                    break;

                case 5:
                    manager.showExpenses();
                    System.out.print("Enter record number to delete (starting from 0): ");
                    int index = sc.nextInt();
                    sc.nextLine();
                    manager.deleteExpense(index);
                    break;

                case 6:
                    fileManager.saveExpenses(manager.getExpenses());
                    break;

                case 0:
                    fileManager.saveExpenses(manager.getExpenses());
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}