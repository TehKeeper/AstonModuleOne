/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.model.samples;

import com.mycompany.astonmoduleone.data.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/**
 *
 * @author lexme
 */
public class UserConsoleView {

    private boolean exitCodeAccepted;
    private ProgMode progMode = ProgMode.REGULAR;
    private ArrayList<String> printList = new ArrayList<String>();

    private Bus[] busesSample = new Bus[]{new Bus(123, "Nissan", 25000), new Bus(358, "Icarus", 25000)};

    private boolean entrySearch(String result) {
        if (!result.toLowerCase().contains("search")) {
            return false;
        }

        String[] split = result.split(" ");
        if (split.length != 2) {
            System.out.println("Incorrect command");
            return true;
        }

        OutRecord<Bus> sample = searchForBus(split[1]);
        if (sample.result()) {
            System.out.println("Bus found! Number: " + sample.outValue().getNumber() + ", Mileage: " + sample.outValue().getMileage());
        }
        else{
            System.out.println("No such bus found");
        }

        return true;
    }

    private OutRecord<Bus> searchForBus(String modelName) {
        for (int i = 0; i < busesSample.length; i++) {
            if (busesSample[i].getModel().equals(modelName)) {
                return new OutRecord<Bus>(true, busesSample[i]);
            }
        }

        return new OutRecord<Bus>(false, null);
    }

    enum ProgMode {
        REGULAR,
        INPUT,
    }

    public void uiLoop() {
        System.out.println("Hello World!");

        BufferedReader r = new BufferedReader(
                new InputStreamReader(System.in));
        String result = "";

        while (!exitCodeAccepted) {
            try {
                result = r.readLine();
            } catch (Exception e) {
                continue;

            }

            if (entrySearch(result)) {
                continue;
            }

            switch (result.toLowerCase()) {
                case "exit":
                    exitCodeAccepted = true;
                    break;
                case "begin input":
                    progMode = ProgMode.INPUT;
                    break;
                case "finish input":
                    progMode = ProgMode.REGULAR;
                    for (int i = 0; i < printList.size(); i++) {
                        System.out.println("Line [" + i + "]: " + printList.get(i));
                    }

                    break;
                default:
                    if (progMode == ProgMode.INPUT) {
                        printList.add(result);
                    }
                    break;
            }

        }

        System.out.println("Goodbye!");
    }

    
}
