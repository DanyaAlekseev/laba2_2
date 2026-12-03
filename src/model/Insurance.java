package model;

public class Insurance {
    private final String name;
    private double pricePerDay;

    public Insurance(String name, double pricePerDay) {
        this.name = name;
        setPricePerDay(pricePerDay);
    }

    public String getName() {
        return name;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        if (pricePerDay < 0) {
            System.out.println("Ошибка: стоимость страховки не может быть отрицательной, установлено значение 0");
            this.pricePerDay = 0;
        } else {
            this.pricePerDay = pricePerDay;
        }
    }
}
