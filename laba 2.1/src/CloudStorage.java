public class CloudStorage {
    private static final double COEF_100GB = 1.0;
    private static final double COEF_512GB = 2.0;
    private static final double COEF_2TB   = 4.0;

    public static final String TARIFF_100GB = "100GB";
    public static final String TARIFF_512GB = "512GB";
    public static final String TARIFF_2TB   = "2TB";

    private final String name;
    private final double basePrice;
    private final String tariff;
    private BackupOption appliedOption = null;

    public CloudStorage(String name, double basePrice, String tariff) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Базовая цена не может быть отрицательной");
        }
        if (basePrice != Math.floor(basePrice)) {
            throw new IllegalArgumentException("Базовая цена должна быть целым числом: " + basePrice);
        }
        if (tariff == null || tariff.isBlank()) {
            throw new IllegalArgumentException("Тариф не может быть пустым");
        }
        this.name = name;
        this.basePrice = basePrice;
        this.tariff = tariff;
    }

    public CloudStorage(String name, double basePrice) {
        this(name, basePrice, TARIFF_100GB);
    }

    public double calculateFinalPrice() {
        return basePrice * coefficientFor(tariff);
    }

    public double calculateFinalPrice(BackupOption option) {
        if (option == null) {
            throw new IllegalArgumentException("Опция не может быть null");
        }
        this.appliedOption = option;
        return calculateFinalPrice() + option.getCost();
    }

    public double enableBackup(BackupOption option, int frequency) {
        if (option == null) {
            throw new IllegalArgumentException("Опция не может быть null");
        }
        if (frequency <= 0) {
            throw new IllegalArgumentException("Частота должна быть положительной: " + frequency);
        }
        this.appliedOption = option;
        return calculateFinalPrice() + option.getCost() * frequency;
    }

    private static double coefficientFor(String tariff) {
        return switch (tariff) {
            case TARIFF_100GB -> COEF_100GB;
            case TARIFF_512GB -> COEF_512GB;
            case TARIFF_2TB   -> COEF_2TB;
            default -> throw new IllegalArgumentException("Неизвестный тариф: " + tariff);
        };
    }

    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public String getTariff() { return tariff; }
    public BackupOption getAppliedOption() { return appliedOption; }
}