package model;

import util.InputValidator;

public final class Car {

    private final float power;
    private final String model;
    private final int year;

    private Car(float power, String model, int year) {
        this.power = power;
        this.model = model;
        this.year = year;
    }

    public float getPower() {
        return power;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "Car{" +
                "\npower=" + power +
                "\nmodel=" + model +
                "\nyear=" + year +
                "\n}\n";
    }

    public static class Builder {

        private float power = 100;
        private String model;
        private int year = 2000;

        public Builder(String model) {
            if (model == null || model.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Модель автомобиля не может быть пустой."
                );
            }

            this.model = model.trim();
        }

        public Builder withPower(float power) {
            if (!Float.isFinite(power) ||
                    power < InputValidator.MIN_POWER ||
                    power > InputValidator.MAX_POWER) {
                throw new IllegalArgumentException(
                        "Некорректная мощность автомобиля."
                );
            }

            this.power = power;
            return this;
        }

        public Builder withYear(int year) {
            if (year < InputValidator.MIN_YEAR ||
                    year > InputValidator.MAX_YEAR) {
                throw new IllegalArgumentException(
                        "Некорректный год выпуска автомобиля."
                );
            }

            this.year = year;
            return this;
        }

        public Car build() {
            return new Car(power, model, year);
        }
    }
}