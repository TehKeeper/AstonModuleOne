/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.astonmoduleone.model.interfaces;

import com.mycompany.astonmoduleone.data.Pair;
import com.mycompany.astonmoduleone.view.enums.FieldSortMode;
import java.io.IOException;

/**
 *
 * @author lexme
 */
public interface UiBridge {

    void readFromFile(Pair<Integer, String> pair);

    void readManually(Integer t);

    void generateAndWrite(Pair<Integer, String> pair) throws Exception;

    void generateRandom(Integer t);

    /**
     * OBSOLETE! now required element type
     * @param t
     */
    void showElement(Integer t);

    void writeCollectionToFile(String path);


    
    
    /**
     * Выбор переменной, по которой должна проводиться сортировка
     * @param busVariableType 
     */
    //void sortBy(String busVariableType);
    
    /**
     * Выбор типа сортировщика
     * @param sorterType 
     */
    //void sortWith(String sorterType);
    
}
