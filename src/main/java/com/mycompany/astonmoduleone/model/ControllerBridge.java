/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.model;

import com.mycompany.astonmoduleone.data.Pair;
import com.mycompany.astonmoduleone.model.interfaces.BusFileWriter;
import com.mycompany.astonmoduleone.model.interfaces.UiBridge;
import com.mycompany.astonmoduleone.model.logic.collectionGenerators.BusRandomGeneratorBase;
import java.io.IOException;

/**
 *
 * @author lexme
 */
public class ControllerBridge implements UiBridge {

    private final BusRandomGeneratorBase busGenerator;
    private final BusFileWriter writer;

    public ControllerBridge(BusRandomGeneratorBase busGenerator, BusFileWriter writer) {
        this.busGenerator = busGenerator;
        this.writer = writer;
        
    }

    @Override
    public void readFromFile(Pair<Integer, String> pair) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void readManually(Integer t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void generateAndWrite(Pair<Integer, String> t) {
        try{
             writer.write(t.b(), busGenerator.getCollectionRecord(t.a()));
        }catch(Exception e){
            System.out.println("[ERROR] "+e);
        }
        
    }

    @Override
    public void generateRandom(Integer t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void showElement(Integer t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void writeCollectionToFile(String t) {
        
    }
    
}
