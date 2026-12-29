/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

import com.mycompany.astonmoduleone.data.Pair;
import java.util.function.Consumer;

/**
 *
 * @author lexme
 */
public class SourceWriter extends ReaderCommand<Pair<Integer, String>> {

    @Override
    protected int getCommandInLineCount() {
        return -1;
    }

    public SourceWriter(Consumer<Pair<Integer, String>> handler) {
        super(handler);
    }

    @Override
    protected String getCommandKey() {
        return "generatesource";
    }

    private String filePath = "";
    private int intAmount = 0;

    @Override
    protected Pair<Integer, String> convert(CommandInputParams behavoiurParams) {
        return new Pair<Integer, String>(intAmount, filePath);
    }

    @Override
    protected boolean parseArray(String[] outValue) {
        filePath="";
        int pathLength = outValue.length;
        for (int i = 2; i < pathLength; i++) {
            filePath+=outValue[i]+(i<pathLength-1?" ":"");
        }
        
        intAmount = Integer.parseInt(outValue[1].trim());
        return true;

    }
}
