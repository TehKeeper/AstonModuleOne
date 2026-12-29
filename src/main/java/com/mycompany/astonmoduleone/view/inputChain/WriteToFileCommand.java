/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

import com.mycompany.astonmoduleone.data.OutRecord;
import com.mycompany.astonmoduleone.view.enums.UserCommandMode;
import java.util.function.Consumer;

/**
 *
 * @author lexme
 */
public class WriteToFileCommand extends AbstractCommandConsumerNode<String> {

    public WriteToFileCommand(Consumer<String> handler) {
        super(handler);
    }

    @Override
    protected String convert(CommandInputParams behavoiurParams) {
       return behavoiurParams.command().split(" ")[1];
    }

    @Override
    protected boolean conditionsMet(CommandInputParams behavoiurParams) {
        if (behavoiurParams.mode() != UserCommandMode.REGULAR) {
            return false;
        }

        String[] splitString = behavoiurParams.command().split(" ");
        if (splitString.length != 2) {
            return false;
        }

        if (!splitString[0].equals("write")) {
            return false;
        }

        return true;
    }
    
}
