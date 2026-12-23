/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.astonmoduleone;

import com.mycompany.astonmoduleone.view.samples.UserConsoleView;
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
        
        uiView.collectionUiLoop();
        
    }
}
