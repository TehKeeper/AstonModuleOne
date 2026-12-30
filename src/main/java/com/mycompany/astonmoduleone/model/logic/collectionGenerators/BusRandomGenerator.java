/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.model.logic.collectionGenerators;

import com.mycompany.astonmoduleone.data.Bus;

/**
 * Генерирует массив длиной amount элементов
 *
 * @author lexme
 */
public class BusRandomGenerator extends BusRandomGeneratorBase {

    public BusRandomGenerator() {

    }

    protected Bus getRandomBus() {
        Bus result = Bus.BusBuilder.builder()
                .setModel(getRandomModel())
                .setMileage(random.nextInt(1,99999))
                .setNumber(random.nextInt(1,999))
                .build();
        return result;
    }

}
