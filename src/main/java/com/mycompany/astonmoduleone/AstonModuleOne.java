/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.astonmoduleone;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/**
 *
 * @author lexme
 */
public class AstonModuleOne {

    private static boolean exitCodeAccepted;
    private static ProgMode progMode = ProgMode.REGULAR;
    private static ArrayList<String> printList = new ArrayList<String>();

    enum ProgMode {
        REGULAR,
        INPUT,
    }

    public static void main(String[] args) {
        var uiView = new UserConsoleView();
        
        uiView.uiLoop();
        
        
        /*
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
*/
    }
}
