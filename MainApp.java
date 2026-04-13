import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TransactionManager manager = new TransactionManager();

        while (true) {
            System.out.println("\n1. Add Transaction");
            System.out.println("2. View Transactions");
            System.out.println("3. Delete Transaction");
            System.out.println("4. Check Balance");
            System.out.println("5. Filter by Category");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        Integer id = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        Double amount = sc.nextDouble();

                        System.out.print("Enter Category: ");
                        String category = sc.next();

                        System.out.print("Type (1=Income, 2=Expense): ");
                        int type = sc.nextInt();

                        Transaction t;
                        if (type == 1) {
                            t = new Income(id, amount, category);
                        } else {
                            if (manager.getBalance() < amount) {
                                throw new InsufficientFundsException("Not enough balance!");
                            }
                            t = new Expense(id, amount, category);
                        }

                        manager.addTransaction(t);
                        System.out.println("Transaction Added!");
                        break;

                    case 2:
                        manager.viewTransactions();
                        break;

                    case 3:
                        System.out.print("Enter ID to delete: ");
                        Integer delId = sc.nextInt();
                        manager.deleteTransaction(delId);
                        break;

                    case 4:
                        System.out.println("Balance: " + manager.getBalance());
                        break;

                    case 5:
                        System.out.print("Enter category: ");
                        String cat = sc.next();
                        manager.filterByCategory(cat);
                        break;

                    case 6:
                        sc.close();
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}