```mermaid
classDiagram
    class NotificationService {
        <<interface>>
        +sendNotification(String message, String recipient) void
    }
    class EmailNotification {
        +sendNotification(String message, String recipient) void
    }
    class SmsNotification {
        +sendNotification(String message, String recipient) void
    }
    class Insurance {
        -String name
        -double pricePerDay
        +Insurance(String name, double pricePerDay)
        +getName() String
        +getPricePerDay() double
        +setPricePerDay(double pricePerDay) void
    }
    class Car {
        <<abstract>>
        -String model
        -double baseDailyPrice
        -String tariff
        -Insurance appliedInsurance
        +Car(String model, double baseDailyPrice)
        +Car(String model, double baseDailyPrice, String tariff)
        +calculateCost()* double
        +calculateCost(Insurance insurance) double
        +calculateCost(int days) double
        +calculateCost(int days, double discount) double
        #getTariffCoefficient() double
    }
    class PersonalCar {
        +PersonalCar(String model, double baseDailyPrice)
        +PersonalCar(String model, double baseDailyPrice, String tariff)
        +calculateCost() double
    }
    class CorporateCar {
        -int activeCarsCount
        +CorporateCar(String model, double baseDailyPrice, String tariff, int activeCarsCount)
        +calculateCost() double
        +calculateCost(int days, double discount) double
        +getActiveCarsCount() int
    }
    class RentalManager {
        -int totalOrdersCount$-double totalRevenue$
        -NotificationService notificationService
        +RentalManager(NotificationService notificationService)
        +processRental(Car car, String contact, double finalPrice) void
        +getTotalOrdersCount()$ int
        +getTotalRevenue()$ double
        +printGlobalStats()$ void
    }
    class Main {
        +main(String[] args)$ void
    }

    NotificationService <|.. EmailNotification
    NotificationService <|.. SmsNotification
    Car <|-- PersonalCar
    Car <|-- CorporateCar
    Car o-- Insurance : appliedInsurance
    RentalManager o-- NotificationService : notificationService
    RentalManager ..> Car : uses
    Main ..> RentalManager : creates
    Main ..> PersonalCar : creates
    Main ..> CorporateCar : creates
