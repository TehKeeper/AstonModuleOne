/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

/**
 *
 * @author lexme
 */
public abstract class AbstractCommandNode {

    private AbstractCommandNode nextNode;
    private boolean hasNextNode;
    private final Runnable handler;

    public AbstractCommandNode(Runnable handler) {
        this.handler = handler;
    }

    public void execute(CommandInputParams behavoiurParams) {
        if (conditionsMet(behavoiurParams)) {
            if (handler != null) {
                handler.run();
            }
            return;
        }

        if (hasNextNode) {
            nextNode.execute(behavoiurParams);
            return;
        }

        return;

    }

    protected abstract boolean conditionsMet(CommandInputParams behavoiurParams);

    public AbstractCommandNode then(AbstractCommandNode nextNode) {
        this.nextNode = nextNode;
        this.hasNextNode = nextNode != null;
        return nextNode;
    }

    protected String commandToLower(CommandInputParams behavoiurParams) {
        return behavoiurParams.command().toLowerCase();
    }
}
