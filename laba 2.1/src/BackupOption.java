public class BackupOption {
    private final String name;
    private double cost;

    public BackupOption(String name, double cost) {
        this.name = name;
        setCost(cost);
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        if (cost < 0) {
            throw new IllegalArgumentException("Стоимость не может быть отрицательной: " + cost);
        }
        if (cost != Math.floor(cost)) {
            throw new IllegalArgumentException("Стоимость должна быть целым числом: " + cost);
        }
        this.cost = cost;
    }
}