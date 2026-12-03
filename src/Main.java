import billing.RentalManager;
import model.Car;
import model.CorporateCar;
import model.Insurance;
import model.PersonalCar;
import service.NotificationService;
import service.impl.EmailNotification;
import service.impl.SmsNotification;

public class Main {
    public static void main(String[] args) {
        NotificationService smsService = new SmsNotification();
        NotificationService emailService = new EmailNotification();

        Insurance kasko = new Insurance("КАСКО", 1000);
        RentalManager smsManager = new RentalManager(smsService);
        Car personalCar = new PersonalCar("Changan pro max cherry vonychee", 2500, "COMFORT");
        System.out.println("Цена Changan pro max cherry vonychee за день со страховкой: " + personalCar.calculateCost(kasko) + " руб.");
        smsManager.processRental(personalCar, "+79117391440", personalCar.calculateCost(5, 10));
        System.out.println();
        Car corporateCar2 = new CorporateCar("Toyota mark II (намоталась на столб)", 20000, "PREMIER", 5);
        RentalManager emailManager = new RentalManager(emailService);
        Car corporateCar = new CorporateCar("LADA Iskra 2001", 2000, "BUSINESS", 5);
        System.out.println("Цена за день за Lada Iskra 2001: " + corporateCar.calculateCost() + " руб.");
        System.out.println("Цена за день за Lada Vestern 2005: " + corporateCar2.calculateCost() + " руб.");
        emailManager.processRental(corporateCar, "alekseev@boss.vip", corporateCar.calculateCost(2, 10));
        RentalManager.printGlobalStats();

        System.out.println("\n- - - Проверка некорректных значений - - -\n");
        Car wrongPrice = new PersonalCar("test car", -500);
        System.out.println("Цена за день: " + wrongPrice.calculateCost() + " руб.");
        Car wrongCount = new CorporateCar("test car", 1000, "ECONOMY", 0);
        System.out.println("Цена за день: " + wrongCount.calculateCost() + " руб.");
        Car wrongTariff = new PersonalCar("test car", 1000, "VIP");
        System.out.println("Цена за день: " + wrongTariff.calculateCost() + " руб.");
        smsService.sendNotification("Проверка", "12345");
        emailService.sendNotification("Проверка", "logist.company");
    }
}
