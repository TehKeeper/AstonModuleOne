/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.model.interfaces;

import com.mycompany.astonmoduleone.data.*;

/**
 * Интерфейс для преобразования данных об автобусах в экземпляры классов
 * автобусов
 *
 * @author lexme
 */
public interface BusCollectionStrategys {

    /**
     * Принимает количество элементов, из которых должна состоять коллекция и опционалный массив
     * Возвращает запись с результатом успеха процесса преобразования (true - успешно, false - нет) и массив экземпляров классов. При провале возвращает пустой массив.
     * @author lexme
     */
    public OutRecord<Bus[]> getCollectionRecord(int amount, String... inputArray);
}
