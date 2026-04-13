class Expense extends Transaction {
    public Expense(Integer id, Double amount, String category) {
        super(id, amount, category);
    }

    public String getType() {
        return "Expense";
    }
}
