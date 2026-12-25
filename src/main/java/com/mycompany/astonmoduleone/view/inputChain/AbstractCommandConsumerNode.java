/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

import java.util.function.Consumer;

/**
 *
 * @author lexme
 */
public abstract class AbstractCommandConsumerNode<T> extends AbstractCommandNode {

    private final Consumer<T> handler;

    public AbstractCommandConsumerNode(Consumer<T> handler) {
        this.handler = handler;
        super();
    }


    @Override
    protected void runHandler(CommandInputParams behavoiurParams) {
        if (handler != null) {
            handler.accept(convert(behavoiurParams));
        }
    }

    protected String commandToLower(CommandInputParams behavoiurParams) {
        return behavoiurParams.command().toLowerCase();
    }

    protected abstract T convert(CommandInputParams behavoiurParams);
}