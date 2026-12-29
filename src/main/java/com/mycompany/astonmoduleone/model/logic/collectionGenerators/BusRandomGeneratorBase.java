/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.model.logic.collectionGenerators;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.data.OutRecord;
import com.mycompany.astonmoduleone.model.interfaces.BusCollectionStrategys;
import java.util.Random;

/**
 * Базовый класс для рандомных генераторов
 *
 * @author lexme
 */
public abstract class BusRandomGeneratorBase implements BusCollectionStrategys {

    public static final String[] BUS_MODEL_ARRAY = new String[]{
        "ПАЗ",
        "УАЗ",
        "Nissan",
        "Икарус",
        "ЛиАЗ",
        "ЛАЗ",
        "КАвЗ",
        "НефАЗ",
        "МАЗ",
        "Volvo",
        "Mercedes-Benz",
        "MAN",
        "Solaris",
        "ГАЗель",};
    protected final int namesLenght = BusRandomGeneratorBase.BUS_MODEL_ARRAY.length;
    protected final Random random = new Random();

    @Override
    public OutRecord<Bus[]> getCollectionRecord(int amount, String... inputArray) {
        if (amount == 0) {
            return new OutRecord<Bus[]>(false, new Bus[0]);
        }
        Bus[] outArray = new Bus[amount];
        for (int i = 0; i < amount; i++) {
            outArray[i] = getRandomBus();
        }
        return new OutRecord<Bus[]>(true, outArray);
    }

    protected abstract Bus getRandomBus();

    protected String getRandomModel() {
        return BusRandomGeneratorBase.BUS_MODEL_ARRAY[random.nextInt(namesLenght)];
    }

}
