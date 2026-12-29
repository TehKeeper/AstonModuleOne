/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.tools;

import com.mycompany.astonmoduleone.view.enums.FieldSortMode;
import com.mycompany.astonmoduleone.view.enums.SortingMode;
import java.util.Objects;

/**
 *
 * @author lexme
 */
public final class EnumTranslations {

    private EnumTranslations() {
    }

    public static String translate(FieldSortMode mode) {
        Objects.requireNonNull(mode, "mode must not be null");
        return switch (mode) {
            case NUMBER -> "Номер";
            case NAME -> "Модель"; // или "Название"
            case MILEAGE -> "Пробег";
        };
    }

    public static String translate(SortingMode mode) {
        Objects.requireNonNull(mode, "mode must not be null");
        return switch (mode) {
            case BUBBLE -> "Пузырьковая сортировка";
            case QUICK -> "Быстрая сортировка";
            case MERGE -> "Сортировка слиянием";
        };
    }
}
