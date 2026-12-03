package model;

public abstract class Car {
    private static final double ECONOMY_COEFFICIENT = 1.0;
    private static final double COMFORT_COEFFICIENT = 1.4;
    private static final double BUSINESS_COEFFICIENT = 2.2;
    private static final double PREMIER_COEFFICIENT = 22;
    private static final String DEFAULT_TARIFF = "ECONOMY";
    private static final double MIN_PRICE = 100.0;

    private final String model;
    private final double baseDailyPrice;
    private final String tariff;
    private Insurance appliedInsurance = null;

    public Car(String model, double baseDailyPrice) {
        this(model, baseDailyPrice, DEFAULT_TARIFF);
    }

    public Car(String model, double baseDailyPrice, String tariff) {
        if (baseDailyPrice <= 0) {
            System.out.println("Ошибка: базовая цена должна быть больше нуля, установлена цена " + MIN_PRICE);
            this.baseDailyPrice = MIN_PRICE;
        } else {
            this.baseDailyPrice = baseDailyPrice;
        }
        this.model = model;
        this.tariff = tariff.toUpperCase();
    }

    public abstract double calculateCost();
    public double calculateCost(Insurance insurance) {
        if (insurance == null) {
            System.out.println("Ошибка: страховка не задана, цена рассчитана без страховки");
        } else {
            this.appliedInsurance = insurance;
        }
        return getDailyTotal();
    }

    public double calculateCost(int days) {
        if (days <= 0) {
            System.out.println("Ошибка: количество дней должно быть больше нуля, установлено значение 1");
            days = 1;
        }
        return round(getDailyTotal() * days);
    }

    public double calculateCost(int days, double discount) {
        if (discount < 0 || discount > 100) {
            System.out.println("Ошибка: скидка должна быть от 0 до 100%, скидка не применена");
            discount = 0;
        }
        double totalWithoutDiscount = calculateCost(days);
        return round(totalWithoutDiscount * (1.0 - discount / 100));
    }

    protected double getTariffCoefficient() {
        return switch (tariff) {
            case "ECONOMY" -> ECONOMY_COEFFICIENT;
            case "COMFORT" -> COMFORT_COEFFICIENT;
            case "BUSINESS" -> BUSINESS_COEFFICIENT;
            case "PREMIER" -> PREMIER_COEFFICIENT;
            default -> {
                System.out.println("Неизвестный тариф: " + tariff + ". Коэффициент 1.0");
                yield ECONOMY_COEFFICIENT;
            }
        };
    }
    private double getDailyTotal() {
        double daily = calculateCost();
        if (appliedInsurance != null) {
            daily += appliedInsurance.getPricePerDay();
        }
        return round(daily);
    }
    protected static double round(double value) {
        return Math.round(value * 100) / 100.0;
    }
    public String getModel() {
        return model;
    }
    public double getBaseDailyPrice() {
        return baseDailyPrice;
    }
    public String getTariff() {
        return tariff;
    }
    public Insurance getAppliedInsurance() {
        return appliedInsurance;
    }
}
