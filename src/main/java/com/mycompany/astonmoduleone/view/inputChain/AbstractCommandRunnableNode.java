/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

/**
 *
 * @author lexme
 */
public abstract class AbstractCommandRunnableNode extends AbstractCommandNode {

    private final Runnable handler;

    public AbstractCommandRunnableNode(Runnable handler) {
        this.handler = handler;
        super();
    }


    @Override
    protected void runHandler(CommandInputParams behavoiurParams) {
        if (handler != null) {
            handler.run();
        }
    }

    protected String commandToLower(CommandInputParams behavoiurParams) {
        return behavoiurParams.command().toLowerCase();
    }
}


