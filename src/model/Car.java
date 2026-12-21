package model;

public class Car {
    private final float power;
    private final String model;
    private final int year;

    private Car(float power, String model, int year) {
        this.power = power;
        this.model = model;
        this.year = year;
    }

    @Override 
    public String toString() {
        return "Car{" +
            "\npower=" + this.power +
            "\nmodel=" + this.model +
            "\nyear=" + this.year +
            "\n}\n";
    }

    static class Builder {
        private float power = 100;
        private String brand;
        private int year = 2000;

        public Builder(String brand) {
            this.brand = brand;
        }

        public Builder withWeightInTons(float power) {
            this.power = power;
            return this;
        }

        public Builder withYear(int year) {
            this.year = year;
            return this;
        }

        public Car build() {
            return new Car(power, brand, year);
        }
    }
}