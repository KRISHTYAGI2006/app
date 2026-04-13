import java.util.*;

class TransactionManager {
    private List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction t) throws Exception {
        if (t.getAmount() <= 0) {
            throw new InvalidAmountException("Amount must be positive!");
        }

        for (Transaction tx : transactions) {
            if (tx.getId().equals(t.getId())) {
                throw new DuplicateTransactionException("Duplicate ID!");
            }
        }

        transactions.add(t);
    }

    public void deleteTransaction(Integer id) {
        transactions.removeIf(t -> t.getId().equals(id));
    }

    public void viewTransactions() {
        for (Transaction t : transactions) {
            System.out.println(t.getId() + " | " + t.getType() + " | " +
                    t.getAmount() + " | " + t.getCategory());
        }
    }

    public Double getBalance() {
        Double balance = 0.0;
        for (Transaction t : transactions) {
            if (t instanceof Income) {
                balance += t.getAmount();
            } else {
                balance -= t.getAmount();
            }
        }
        return balance;
    }

    public void filterByCategory(String category) {
        for (Transaction t : transactions) {
            if (t.getCategory().equalsIgnoreCase(category)) {
                System.out.println(t.getId() + " | " + t.getType() +
                        " | " + t.getAmount());
            }
        }
    }
}
