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
public class SortingCommand extends AbstractCommandConsumerNode<String> {

    private String sorterName = "";
    private final String commandKey;

    public SortingCommand(String key, Consumer<String> handler) {
        System.out.println("[DEBUG] Sort Key constructor: " + key);
        this.commandKey = key.toLowerCase();
        super(handler);

    }

    @Override
    protected String convert(CommandInputParams behavoiurParams) {
        return sorterName;
    }
    
    @Override
    protected boolean conditionsMet(CommandInputParams behavoiurParams) {
        if (behavoiurParams.mode() != UserCommandMode.REGULAR) {
            return false;
        }

        String[] splitString = behavoiurParams.command().trim().split(" ");
        if (splitString.length != 2) {
            return false;
        }

        sorterName=splitString[1];
        return splitString[0].toLowerCase().equals(commandKey) && !sorterName.isEmpty();
    }
}
