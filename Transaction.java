abstract class Transaction {
    private Integer id;
    private Double amount;
    private String category;

    public Transaction(Integer id, Double amount, String category) {
        this.id = id;
        this.amount = amount;
        this.category = category;
    }

    public Integer getId() { return id; }
    public Double getAmount() { return amount; }
    public String getCategory() { return category; }

    public abstract String getType();
}
    

