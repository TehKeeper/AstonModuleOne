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
public abstract class ReaderCommand<T> extends AbstractCommandConsumerNode<T> {

    protected int intAmount = 0;
    private final OutRecord<String[]> defaultString = new OutRecord<String[]>(false, new String[0]);

    public ReaderCommand(Consumer<T> handler) {
        super(handler);
    }

    @Override
    protected boolean conditionsMet(CommandInputParams behavoiurParams) {
        intAmount = 0;
        OutRecord<String[]> resultRec = conditionsResult(behavoiurParams);
        //System.out.println("[DEBUG] Conditions for key [" + getCommandKey() + "] result record " + resultRec + "");
        return resultRec.result() && parseArray(resultRec.outValue());
    }

    private OutRecord<String[]> conditionsResult(CommandInputParams behavoiurParams) {
        intAmount = 0;
        if (behavoiurParams.mode() != UserCommandMode.REGULAR) {
            return defaultString;
        }

        String[] splitString = behavoiurParams.command().split(" ");
        //System.out.println("[DEBUG] Command [" + getCommandKey() + "] argument count: " + splitString.length + ", expected: " + getCommandInLineCount());
        if (splitString.length != getCommandInLineCount() && getCommandInLineCount() > 0) {
            return defaultString;
        }

        boolean commandKeyMatch = !splitString[0].toLowerCase().equals(getCommandKey());
        //System.out.println("[DEBUG] Command key match[" + commandKeyMatch);
        if (commandKeyMatch) {
            return defaultString;
        }

        try {
            Integer.parseInt(splitString[1].trim());
        } catch (Exception e) {
            return defaultString;
        }

        return new OutRecord<String[]>(true, splitString);
    }

    protected abstract boolean parseArray(String[] outValue);

    protected abstract String getCommandKey();

    protected abstract int getCommandInLineCount();

}
