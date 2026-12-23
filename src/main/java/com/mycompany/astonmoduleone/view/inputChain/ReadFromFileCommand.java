/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

import com.mycompany.astonmoduleone.data.Pair;
import com.mycompany.astonmoduleone.view.UserCommandMode;
import java.util.function.Consumer;

/**
 *
 * @author lexme
 */
public class ReadFromFileCommand extends AbstractCommandConsumerNode<Pair<Integer, String>> {

    public ReadFromFileCommand(Consumer<Pair<Integer, String>> handler) {
        super(handler);
    }

    private String filePath = "";
    private int intAmount = 0;

    @Override
    protected boolean conditionsMet(CommandInputParams behavoiurParams) {
        if (behavoiurParams.mode() != UserCommandMode.REGULAR) {
            return false;
        }

        String[] splitString = behavoiurParams.command().split(" ");
        if (splitString.length != 3) {
            return false;
        }

        if (!splitString[0].equals("read")) {
            return false;
        }

        try {
            intAmount = Integer.parseInt(splitString[1].trim());
        } catch (Exception e) {
            return false;
        }

        filePath = splitString[2].trim();
        //System.out.println("[DEBUG] Try read ["+intAmount+"] from file: "+filePath);
        return true;
    }

    @Override
    protected Pair<Integer, String> convert(CommandInputParams behavoiurParams) {
        return new Pair<Integer, String>(intAmount, filePath);
    }

}
