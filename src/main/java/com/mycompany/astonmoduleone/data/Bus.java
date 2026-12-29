/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.data;

import java.util.Objects;

/**
 *
 * @author lexme
 */
public class Bus {

    /**
     * Номер автобуса
     */
    private final int number;
    /**
     * Модель
     */
    private final String model;
    /**
     * Пробег
     */
    private final int mileage;

    public Bus(int number, String model, int mileage) {
        this.number = number;
        this.model = model;
        this.mileage = mileage;
    }

    /**
     * Получение номера автобуса
     */
    public int getNumber() {
        return number;
    }

    public int getMileage() {
        return mileage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Bus)) {
            return false;
        }
        Bus typeO = (Bus) o;
        return Objects.equals(number, typeO.number) && Objects.equals(model, typeO.model) && Objects.equals(mileage, typeO.mileage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, model, mileage);
    }

    public String getModel() {
        return model;
    }

    @Override
    public String toString() {
        return "" + number + " | " + model + " | " + mileage;
    }

    public static class BusBuilder {
        private int number;
        private String model;
        private int mileage;

        BusBuilder () {

        }

        public BusBuilder setNumber(int number) {
            if (number <= 0) {
                throw new IllegalArgumentException("Номер автобуса должен быть положительным, получено: " + number);
            }
            this.number = number;
            return this;
        }

        public BusBuilder setModel(String model) {
            if (model == null || model.isBlank()) {
                throw new IllegalArgumentException("Модель автобуса не может быть null или пустой, получено: " + model);
            }
            this.model = model;
            return this;
        }

        public BusBuilder setMileage(int mileage) {
            if (mileage < 0) {
                throw new IllegalArgumentException("Пробег не может быть отрицательным, получено: " + mileage);
            }
            this.mileage = mileage;
            return this;
        }

        public Bus build () {
            if (number <= 0) {
                throw new IllegalStateException("Номер не задан или некорректен: " + number);
            }
            if (model == null || model.isBlank()) {
                throw new IllegalStateException("Модель не задана или некорректна");
            }
            if (mileage < 0) {
                throw new IllegalStateException("Пробег некорректен: " + mileage);
            }
            return new Bus(number, model, mileage);
        }

        @Override
        public String toString() {
            return "BusBuilder{" +
                    "number=" + number +
                    ", model='" + model + '\'' +
                    ", mileage=" + mileage +
                    '}';
        }

        public static BusBuilder builder () {
            return new BusBuilder();
        }
    }
}
