/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

import com.mycompany.astonmoduleone.view.enums.UserCommandMode;
import java.util.function.Consumer;

/**
 *
 * @author lexme
 */
public class ManualLineInput extends AbstractCommandConsumerNode<String> {

    public ManualLineInput(Consumer<String> handler) {
        super(handler);
    }

    @Override
    protected String convert(CommandInputParams behavoiurParams) {
        return behavoiurParams.command();
    }

    @Override
    protected boolean conditionsMet(CommandInputParams behavoiurParams) {
        return behavoiurParams.mode() == UserCommandMode.INPUT;
    }

}
