package model;

public class PersonalCar extends Car {
    public PersonalCar(String model, double baseDailyPrice) {
        super(model, baseDailyPrice);
    }
    public PersonalCar(String model, double baseDailyPrice, String tariff) {
        super(model, baseDailyPrice, tariff);
    }
    @Override
    public double calculateCost() {
        return round(getBaseDailyPrice() * getTariffCoefficient());
    }
}
