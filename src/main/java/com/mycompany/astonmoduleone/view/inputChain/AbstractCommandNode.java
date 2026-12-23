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

    public AbstractCommandNode() {
    }

    public void execute(CommandInputParams behavoiurParams) {
        if (conditionsMet(behavoiurParams)) {
            runHandler(behavoiurParams);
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

    protected abstract void runHandler(CommandInputParams behavoiurParams);
}
