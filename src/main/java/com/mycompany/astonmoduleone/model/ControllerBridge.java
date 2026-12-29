/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.model;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.data.Pair;
import com.mycompany.astonmoduleone.model.interfaces.BusFileWriter;
import com.mycompany.astonmoduleone.model.interfaces.DisplayMessage;
import com.mycompany.astonmoduleone.model.interfaces.UiBridgeWithSorting;
import com.mycompany.astonmoduleone.model.logic.collectionGenerators.BusRandomGeneratorBase;
import com.mycompany.astonmoduleone.tools.EnumTranslations;
import com.mycompany.astonmoduleone.view.enums.FieldSortMode;
import com.mycompany.astonmoduleone.view.enums.SortingMode;
import com.mycompany.astonmoduleone.view.samples.UserConsoleView;

/**
 *
 * @author lexme
 */
public class ControllerBridge implements UiBridgeWithSorting {

    private final BusRandomGeneratorBase busGenerator;
    private final BusFileWriter writer;

    private FieldSortMode fieldMode = FieldSortMode.NUMBER;
    private SortingMode sortMode = SortingMode.BUBBLE;
    private DisplayMessage<Bus> uiView;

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
    public void generateAndWrite(Pair<Integer, String> t) throws Exception {
        writer.write(t.b(), busGenerator.getCollectionRecord(t.a()));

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

    public void sortBy(String busVariableType) {
        System.out.println("[DEBUG] Bridge: sort by");
    }

    public void sortWith(String sorterType) {
        System.out.println("[DEBUG] Bridge: sort with");
    }

    @Override
    public void sortBy(FieldSortMode fieldSortType) {
        fieldMode = fieldSortType;
        displaySortingParams();
    }

    @Override
    public void sortWith(SortingMode sortingType) {
        sortMode = sortingType;
        displaySortingParams();

    }

    @Override
    public void setView(UserConsoleView uiView) {
        this.uiView = uiView;
        System.out.println("[DEBUG] View set: " + uiView);
    }

    @Override
    public void displaySortingParams() {
        System.out.println("Текущая сортировка: [" + EnumTranslations.translate(sortMode) + "], текущее поле для сортировки: [" + EnumTranslations.translate(fieldMode) + "]");
    }

}
