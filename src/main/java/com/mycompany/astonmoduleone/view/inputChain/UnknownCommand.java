/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

/**
 *
 * @author lexme
 */ 
public class UnknownCommand extends AbstractCommandRunnableNode {

    public UnknownCommand(Runnable handler) {
        super(handler);
    }

    @Override
    protected boolean conditionsMet(CommandInputParams behavoiurParams) {
        System.out.println("Команда не распознана. Введите help для списка доступных команд.");
        return true;
    }
    
}
