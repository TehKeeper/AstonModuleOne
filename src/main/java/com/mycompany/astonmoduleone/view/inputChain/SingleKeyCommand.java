/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.inputChain;

import com.mycompany.astonmoduleone.view.enums.UserCommandMode;

/**
 *
 * @author lexme
 */
public class SingleKeyCommand extends AbstractCommandRunnableNode {

    private final String key;
    private UserCommandMode expectedMode;

    public SingleKeyCommand(String key, Runnable handler) {
        expectedMode = UserCommandMode.REGULAR;
        this.key = key;
        super(handler);
    }

    public SingleKeyCommand(String key, UserCommandMode expectedMode, Runnable handler) {
        this.expectedMode = expectedMode;
        this.key = key;
        super(handler);
    }

    @Override
    protected boolean conditionsMet(CommandInputParams behavoiurParams) {
        /*
        System.out.println("[DEBUG] Command ["+key+"]: " + behavoiurParams.command().toLowerCase() + ", equals: " + behavoiurParams.command().toLowerCase().equals(key)
                + ", expected mode: " + expectedMode + ", param mode: " + behavoiurParams.mode()+", match: "+ (behavoiurParams.mode() == expectedMode)
        );
*/
        return behavoiurParams.command().toLowerCase().equals(key) && (behavoiurParams.mode() == expectedMode || expectedMode == UserCommandMode.ANY);

    }

}
