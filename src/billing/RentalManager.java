package billing;

import model.Car;
import service.NotificationService;

public class RentalManager {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0;
    private final NotificationService notificationService;
    public RentalManager(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    public void processRental(Car car, String contact, double finalPrice) {
        totalRevenue += finalPrice;
        totalOrdersCount++;

        String message = String.format("Аренда оплачена. Машина: %s. Тариф: %s. К оплате: %.2f руб.",
                car.getModel(), car.getTariff(), finalPrice);
        if (car.getAppliedInsurance() != null) {
            message += String.format(" Страховка: %s (%.2f руб. в день).",
                    car.getAppliedInsurance().getName(), car.getAppliedInsurance().getPricePerDay());
        }
        notificationService.sendNotification(message, contact);
    }
    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }
    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void printGlobalStats() {
        System.out.println("- - - - ПОЛНАЯ СТАТИСТИКА ДОХОДОВ ОТ АРЕНДЫ АВТО - - - -");
        System.out.println("- - - - Всего оплаченных аренд: " + totalOrdersCount);
        System.out.println("- - - - Общая выручка: " + totalRevenue + " руб.");
    }
}
