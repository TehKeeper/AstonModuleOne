/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

import com.mycompany.astonmoduleone.data.OutRecord;
import com.mycompany.astonmoduleone.view.UserCommandMode;
import java.util.function.Consumer;

/**
 *
 * @author lexme
 */
public abstract class ReaderCommand<T> extends AbstractCommandConsumerNode<T> {

    
    
    protected int intAmount = 0;

    public ReaderCommand(Consumer<T> handler) {
        super(handler);
    }

    @Override
    protected boolean conditionsMet(CommandInputParams behavoiurParams) {
        intAmount = 0;
        OutRecord<String[]> resultRec = conditionsResult(behavoiurParams);

        return resultRec.result() && parseArray(resultRec.outValue());
    }

    
    private OutRecord<String[]> conditionsResult(CommandInputParams behavoiurParams) {
        intAmount = 0;
        if (behavoiurParams.mode() != UserCommandMode.REGULAR) {
            return new OutRecord<String[]>(false, new String[0]);
        }

        String[] splitString = behavoiurParams.command().split(" ");
        if (splitString.length != getCommandInLineCount()) {
            return new OutRecord<String[]>(false, new String[0]);
        }

        if (!splitString[0].equals(getCommandKey())) {
            return new OutRecord<String[]>(false, new String[0]);
        }

        try {
            Integer.parseInt(splitString[1].trim());
        } catch (Exception e) {
            return new OutRecord<String[]>(false, new String[0]);
        }

        return new OutRecord<String[]>(true, splitString);
    }

    protected abstract boolean parseArray(String[] outValue);
    
    protected abstract String getCommandKey();

    protected abstract int getCommandInLineCount();

}
