package model;
public class CorporateCar extends Car {
    private final int activeCarsCount;
    public CorporateCar(String model, double baseDailyPrice, String tariff, int activeCarsCount) {
        super(model, baseDailyPrice, tariff);
        if (activeCarsCount < 1) {
            System.out.println("Ошибка: количество машин не может быть меньше 1, установлено значение 1");
            this.activeCarsCount = 1;
        } else {
            this.activeCarsCount = activeCarsCount;
        }
    }
    @Override
    public double calculateCost() {
        return round(getBaseDailyPrice() * getTariffCoefficient() * activeCarsCount);
    }

    @Override
    public double calculateCost(int days, double discount) {
        System.out.println("- - - Скидки для юридических лиц не применяются");
        return calculateCost(days);
    }
    public int getActiveCarsCount() {
        return activeCarsCount;
    }
}
