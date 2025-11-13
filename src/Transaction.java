public class Transaction {
    private final String type; // "pemasukan" dan "pengeluaran"
    private final String description;
    private final double amount; // berapa banyak saldo

    public Transaction(String type, String description, double amount) {
        this.type = type;
        this.description = description;
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return type + " | " + description + " | Rp " + String.format("%,.2f", amount);
    }
}