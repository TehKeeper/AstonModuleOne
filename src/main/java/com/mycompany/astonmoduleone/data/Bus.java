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
    
    

}
