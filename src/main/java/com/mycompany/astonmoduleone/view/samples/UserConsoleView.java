/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.samples;

import com.mycompany.astonmoduleone.data.*;
import com.mycompany.astonmoduleone.model.interfaces.DisplayMessage;
import com.mycompany.astonmoduleone.model.interfaces.SortingSelector;
import com.mycompany.astonmoduleone.model.interfaces.UiBridge;
import com.mycompany.astonmoduleone.model.interfaces.UiBridgeWithSorting;
import com.mycompany.astonmoduleone.view.enums.*;
import com.mycompany.astonmoduleone.view.inputChain.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/**
 *
 * @author lexme
 */
public class UserConsoleView implements DisplayMessage<Bus>, UiBridge {
    
    private boolean exitCodeAccepted;
    private UserCommandMode progMode = UserCommandMode.REGULAR;
    private ArrayList<String> printList = new ArrayList<String>();
    
    private Bus[] busesSample = new Bus[]{new Bus(123, "Nissan", 25000), new Bus(358, "Icarus", 25000)};
    AbstractCommandNode commandChain;
    
    private final ArrayList<String> cachedManualLines = new ArrayList<String>();
    private int linesAmount = 0;
    private final UiBridgeWithSorting bridge;
    
    public UserConsoleView(UiBridgeWithSorting bridge) {
        this.bridge = bridge;
        
        commandChain = new SingleKeyCommand("start", UserCommandMode.ANY, this::startMessageAndReset);
        
        commandChain
                .then(new SingleKeyCommand("exit", UserCommandMode.ANY, () -> {
                    exitCodeAccepted = true;
                }))
                .then(new SingleKeyCommand("help", UserCommandMode.ANY, this::helpMessage))
                .then(new ReadFromFileCommand(this::readFromFile))
                .then(new ManualReadCommand(this::readManually))
                .then(new RandomGenCommand(this::generateRandom))
                .then(new SingleKeyCommand("end", UserCommandMode.INPUT, this::finishInput))
                .then(new ManualLineInput(this::readInputLine))
                .then(new WriteToFileCommand(this::writeCollectionToFile))
                .then(new ShowElementCommand(this::showElement))
                .then(new SourceWriter(this::generateAndWrite))
                .then(new SortingCommand("sortWith", this::sortWith))
                .then(new SortingCommand("sortBy", this::sortBy))
                .then(new SingleKeyCommand("displaySort", bridge::displaySortingParams))
                .then(new UnknownCommand(null));
        
    }
    
    public void collectionUiLoop() {
        System.out.println("Добро пожаловать!");
        startMessageAndReset();
        
        BufferedReader r = new BufferedReader(
                new InputStreamReader(System.in));
        String command = "";
        
        while (!exitCodeAccepted) {
            try {
                command = r.readLine();
            } catch (IOException e) {
                wrongCommandMessage();
                continue;
            }
            
            commandChain.execute(new CommandInputParams(command, progMode));
        }
        
        System.out.println("До свидания!");
    }
    
    private void wrongCommandMessage() {
        System.out.println("Команда не распознана. Введите help для списка доступных команд.");
    }
    
    private void startMessageAndReset() {
        cachedManualLines.clear();
        linesAmount = 0;
        progMode = UserCommandMode.REGULAR;
        System.out.println("Для создания коллекции введите: ");
        System.out.println(" ● read [количество элементов] [путь к файлу] для чтения из файла");
        System.out.println(" ● manual [количество элементов] для ручного ввода");
        System.out.println(" ● rand [количество элементов] для создания случайной коллекции");
        System.out.println("help для помощи");
        System.out.println("~~~~~~");
        bridge.displaySortingParams();
        
    }
    
    private void helpMessage() {
        progMode = UserCommandMode.REGULAR;
        System.out.println("start - вернуться к началу программы");
        System.out.println("Для создания коллекции введите: ");
        System.out.println(" ● read [количество элементов] [путь к файлу] для чтения из файла");
        System.out.println(" ● manual [количество элементов] для ручного ввода");
        System.out.println(" ● rand [количество элементов] для создания случайной коллекции");
        System.out.println("~~~~~~");
        System.out.println("sortBy [тип переменной] - выбор переменной для сортировки");
        System.out.println(" ● number - номер автобуса");
        System.out.println(" ● name - по марке автобуса");
        System.out.println(" ● mileage - по пробегу");
        System.out.println("~~~~~~");
        System.out.println("sortWith [тип сортировщика] - выбор сортировщика для сортировки");
        System.out.println(" ● bubble - пузырьковая");
        System.out.println(" ● quick - быстрая");
        System.out.println(" ● merge - объединением");
        System.out.println("~~~~~~");
        System.out.println("write [путь к файлу] - вывести отсортированный массив в файл");
        System.out.println("~~~~~~");
        System.out.println("show [количество элементов] - показать количество вхождения элемента в коллекции");
        System.out.println("help - список команд");
        System.out.println("exit - выход из программы");
        System.out.println("==============================================================h");
    }
    
    @Override
    public void readFromFile(Pair<Integer, String> pair) {
        linesAmount = pair.a();
        System.out.println("[DEBUG] Try read [" + pair.a() + "] from file: " + pair.b());
        bridge.readFromFile(pair);
    }
    
    @Override
    public void readManually(Integer t) {
        progMode = UserCommandMode.INPUT;
        cachedManualLines.clear();
        linesAmount = t;
        System.out.println("[DEBUG] Try read [" + t + "] items manually");
        System.out.println("Введите данные автобусов в формате [номер]<пробел>[модель]<пробел>[пробег]");
        bridge.readManually(t);
        
    }
    
    private void readInputLine(String s) {
        cachedManualLines.add(s);
    }
    
    public void finishInput() {
        progMode = UserCommandMode.REGULAR;
        System.out.println("[DEBUG] Manual input finished");
        for (int i = 0; i < cachedManualLines.size(); i++) {
            System.out.println("[DEBUG]  [" + i + "]:  " + cachedManualLines.get(i));
        }
    }
    
    @Override
    public void generateRandom(Integer t) {
        linesAmount = t;
        System.out.println("[DEBUG] Generate [" + linesAmount + "] random lines");
        bridge.generateRandom(t);
    }
    
    @Override
    public void writeCollectionToFile(String t) {
        System.out.println("[DEBUG] Try write sorted collection to file [" + t + "]");
        bridge.writeCollectionToFile(t);
    }

    /**
     * OBSOLETE! now required element type
     *
     * @param t
     */
    @Override
    public void showElement(Integer t) {
        System.out.println("[DEBUG] Show repetitions of element [" + t + "]");
        bridge.showElement(t);
    }
    
    @Override
    public void display(String message) {
        System.out.println(message);
    }
    
    @Override
    public void displayArray(Bus[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("[" + i + "]:  " + array[i].toString());
        }
    }
    
    @Override
    public void generateAndWrite(Pair<Integer, String> pair) {
        try {
            bridge.generateAndWrite(pair);
            System.out.println("Данные " + pair.a() + " автобусов успешно записаны в файл " + pair.b());
        } catch (Exception e) {
            System.out.println("[ERROR] " + e);
        }
        
    }
    
    public void sortBy(String busVariableType) {
        switch (busVariableType.toLowerCase()) {
            case "number":
                bridge.sortBy(FieldSortMode.NUMBER);
                break;
            case "mileage":
                bridge.sortBy(FieldSortMode.MILEAGE);
                break;
            case "name":
                bridge.sortBy(FieldSortMode.NAME);
                break;
            default:
                System.out.println("Неизвестный вид поля!");
                break;
        }
        
    }
    
    public void sortWith(String sorterType) {
        switch (sorterType.toLowerCase()) {
            case "bubble":
                bridge.sortWith(SortingMode.BUBBLE);
                break;
            case "merge":
                bridge.sortWith(SortingMode.MERGE);
                break;
            case "quick":
                bridge.sortWith(SortingMode.QUICK);
                break;
            default:
                System.out.println("Неизвестный вид поля!");
                break;
        }
    }
}
