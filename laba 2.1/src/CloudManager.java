public class CloudManager {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    private CloudManager() {
    }

    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void registerPayment(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной");
        }
        if (amount != Math.floor(amount)) {
            throw new IllegalArgumentException("Сумма должна быть целым числом: " + amount);
        }
        totalOrdersCount++;
        totalRevenue += amount;
    }

    public static void printGlobalStats() {
        System.out.println("========== ОБЩАЯ СТАТИСТИКА ==========");
        System.out.println("Всего заказов : " + totalOrdersCount);
        System.out.println("Общая выручка : " + totalRevenue);
        System.out.println("======================================");
    }

    public static void main(String[] args) {
        System.out.println("ДОБРО ПОЖАЛОВАТЬ В СИСТЕМУ ОФОРМЛЕНИЯ ПОДПИСОК");
        System.out.println();

        BackupOption daily = new BackupOption("Ежедневный бэкап", 50);

        CloudStorage s100 = new CloudStorage("Подписка 100GB", 500);
        CloudStorage s512 = new CloudStorage("Подписка 512GB", 500, CloudStorage.TARIFF_512GB);
        CloudStorage s2tb = new CloudStorage("Подписка 2TB", 500, CloudStorage.TARIFF_2TB);

        System.out.println("=== ЧАСТЬ 1. ТАРИФЫ БЕЗ ОПЦИЙ ===");
        System.out.println("100GB  (x1.0): " + s100.calculateFinalPrice());
        System.out.println("512GB  (x2.0): " + s512.calculateFinalPrice());
        System.out.println("2TB    (x4.0): " + s2tb.calculateFinalPrice());
        System.out.println();

        System.out.println("=== ЧАСТЬ 2. ТАРИФЫ + ЕЖЕДНЕВНЫЙ БЭКАП (50) ===");
        double p100 = s100.calculateFinalPrice(daily);
        double p512 = s512.calculateFinalPrice(daily);
        double p2tb = s2tb.calculateFinalPrice(daily);
        System.out.println("100GB + бэкап: " + p100);
        System.out.println("512GB + бэкап: " + p512);
        System.out.println("2TB   + бэкап: " + p2tb);
        System.out.println();

        System.out.println("=== ЧАСТЬ 3. БЭКАП ПО ЧАСТОТЕ (3 РАЗА В ДЕНЬ) ===");
        System.out.println("2TB + бэкап x3: " + s2tb.enableBackup(daily, 3));
        System.out.println();

        System.out.println("=== ЧАСТЬ 4. ВСЕ 3 ПЕРЕГРУЗКИ НА ОДНОМ ОБЪЕКТЕ (512GB) ===");
        System.out.println("1) calculateFinalPrice():        " + s512.calculateFinalPrice());
        System.out.println("2) calculateFinalPrice(option):  " + s512.calculateFinalPrice(daily));
        System.out.println("3) enableBackup(option, 2):      " + s512.enableBackup(daily, 2));
        System.out.println();

        System.out.println("=== ЧАСТЬ 5. СТАТИСТИКА ДО ОПЛАТЫ ===");
        printGlobalStats();
        System.out.println();

        registerPayment(p100);
        registerPayment(p512);
        registerPayment(p2tb);

        System.out.println("=== ЧАСТЬ 6. СТАТИСТИКА ПОСЛЕ ОПЛАТЫ ===");
        printGlobalStats();
    }
}