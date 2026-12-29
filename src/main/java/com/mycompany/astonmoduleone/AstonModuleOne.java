/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.astonmoduleone;

import com.mycompany.astonmoduleone.model.ControllerBridge;
import com.mycompany.astonmoduleone.model.FileIO.Output.TextFileWriter;
import com.mycompany.astonmoduleone.model.interfaces.BusFileWriter;
import com.mycompany.astonmoduleone.model.interfaces.UiBridge;
import com.mycompany.astonmoduleone.model.logic.collectionGenerators.*;
import com.mycompany.astonmoduleone.view.samples.UserConsoleView;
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

        BusRandomGeneratorBase busGenerator = new BusRandomGenerator();
        BusFileWriter writer = new TextFileWriter();
        
        UiBridge uiBridge = new ControllerBridge(busGenerator, writer);
        
        
        var uiView = new UserConsoleView(uiBridge);
        
        uiView.collectionUiLoop();
        
    }
}
