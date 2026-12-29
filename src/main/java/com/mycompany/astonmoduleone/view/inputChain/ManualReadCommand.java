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
public class ManualReadCommand extends ReaderCommand<Integer> {

    @Override
    protected int getCommandInLineCount() {
        return 2;
    }

    @Override
    protected String getCommandKey() {
        return "manual";
    }

    public ManualReadCommand(Consumer<Integer> handler) {
        super(handler);
    }

    @Override
    protected Integer convert(CommandInputParams behavoiurParams) {
        return intAmount;
    }

    @Override
    protected boolean parseArray(String[] outValue) {
        intAmount = Integer.parseInt(outValue[1].trim());
        return true;
    }

}
