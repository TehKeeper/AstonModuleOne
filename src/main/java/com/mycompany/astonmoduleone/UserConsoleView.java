/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/**
 *
 * @author lexme
 */
public class UserConsoleView {
    
    private  boolean exitCodeAccepted;
    private  ProgMode progMode = ProgMode.REGULAR;
    private  ArrayList<String> printList = new ArrayList<String>();

    enum ProgMode {
        REGULAR,
        INPUT,
    }
    
    public void uiLoop(){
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
