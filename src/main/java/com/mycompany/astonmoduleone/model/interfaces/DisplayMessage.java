/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.model.interfaces;

/**
 * Интерфейс для вывода сообщений
 * @author lexme
 */
public interface DisplayMessage<T> {
    public void display(String message);
    
    public void displayArray(T[] array);
}
