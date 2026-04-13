class Income extends Transaction {
    public Income(Integer id, Double amount, String category) {
        super(id, amount, category);
    }

    public String getType() {
        return "Income";
    }
}
