/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.astonmoduleone.view.samples;

import com.mycompany.astonmoduleone.data.*;
import com.mycompany.astonmoduleone.view.UserCommandMode;
import com.mycompany.astonmoduleone.view.inputChain.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/**
 *
 * @author lexme
 */
public class UserConsoleView {

    private boolean exitCodeAccepted;
    private UserCommandMode progMode = UserCommandMode.REGULAR;
    private ArrayList<String> printList = new ArrayList<String>();

    private Bus[] busesSample = new Bus[]{new Bus(123, "Nissan", 25000), new Bus(358, "Icarus", 25000)};
    AbstractCommandNode commandChain;

    private final ArrayList<String> cachedManualLines = new ArrayList<String>();
    private int linesAmount = 0;

    public UserConsoleView() {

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
                .then(new UnknownCommand(null));
    }

    private boolean entrySearch(String result) {
        if (!result.toLowerCase().contains("search")) {
            return false;
        }

        String[] split = result.split(" ");
        if (split.length != 2) {
            System.out.println("Incorrect command");
            return true;
        }

        OutRecord<Bus> sample = searchForBus(split[1]);
        if (sample.result()) {
            System.out.println("Bus found! Number: " + sample.outValue().getNumber() + ", Mileage: " + sample.outValue().getMileage());
        } else {
            System.out.println("No such bus found");
        }

        return true;
    }

    private boolean parseNumber(String result) {
        if (!result.toLowerCase().contains("parse")) {
            return false;
        }

        String[] split = result.split(" ");
        if (split.length != 2) {
            System.out.println("Incorrect command");
            return true;
        }

        try {
            System.out.println("Parced number: " + tryParse(split[1]));
            return true;
        } catch (Exception e) {
            System.out.println("Parse exception: " + e);
            return true;
        }
        //return true;
    }

    private OutRecord<Bus> searchForBus(String modelName) {
        for (int i = 0; i < busesSample.length; i++) {
            if (busesSample[i].getModel().equals(modelName)) {
                return new OutRecord<Bus>(true, busesSample[i]);
            }
        }

        return new OutRecord<Bus>(false, null);
    }

    public void uiLoop() {
        System.out.println("Hello World!");

        BufferedReader r = new BufferedReader(
                new InputStreamReader(System.in));
        String result = "";

        while (!exitCodeAccepted) {
            try {
                result = r.readLine();
            } catch (Exception e) {
                continue;

            }

            if (entrySearch(result)) {
                continue;
            }

            if (parseNumber(result)) {
                continue;
            }

            switch (result.toLowerCase()) {
                case "exit":
                    exitCodeAccepted = true;
                    break;
                case "begin input":
                    progMode = UserCommandMode.INPUT;
                    break;
                case "finish input":
                    progMode = UserCommandMode.REGULAR;
                    for (int i = 0; i < printList.size(); i++) {
                        System.out.println("Line [" + i + "]: " + printList.get(i));
                    }

                    break;
                default:
                    if (progMode == UserCommandMode.INPUT) {
                        printList.add(result);
                    }
                    break;
            }

        }

        System.out.println("Goodbye!");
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
            } catch (Exception e) {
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
    }

    private void helpMessage() {
        progMode = UserCommandMode.REGULAR;
        System.out.println("start - вернуться к началу программы");
        System.out.println("Для создания коллекции введите: ");
        System.out.println(" ● read [количество элементов] [путь к файлу] для чтения из файла");
        System.out.println(" ● manual [количество элементов] для ручного ввода");
        System.out.println(" ● rand [количество элементов] для создания случайной коллекции");
        System.out.println("write [путь к файлу] - вывести отсортированный массив в файл");
        System.out.println("show [количество элементов] - показать количество вхождения элемента в коллекции");
        System.out.println("help - список команд");
        System.out.println("exit - выход из программы");

    }

    public void readFromFile(Pair<Integer, String> pair) {
        linesAmount = pair.a();
        System.out.println("[DEBUG] Try read [" + pair.a() + "] from file: " + pair.b());
    }

    private int tryParse(String num) {
        try {
            int n1 = Integer.parseInt(num);
            System.out.println("Nice boy!");
            return n1;
        } catch (Exception e) {
            System.out.println("Naughty boy! That's not a number!");

            throw new IllegalArgumentException();

        }

    }

    private void readManually(Integer t) {
        progMode = UserCommandMode.INPUT;
        cachedManualLines.clear();
        linesAmount = t;
        System.out.println("[DEBUG] Try read [" + t + "] items manually");
        System.out.println("Введите данные автобусов в формате [номер]<пробел>[модель]<пробел>[пробег]");

    }

    private void readInputLine(String s) {
        cachedManualLines.add(s);
    }

    private void finishInput() {
        progMode = UserCommandMode.REGULAR;
        System.out.println("[DEBUG] Manual input finished");
        for (int i = 0; i < cachedManualLines.size(); i++) {
            System.out.println("[DEBUG]  [" + i + "]:  " + cachedManualLines.get(i));
        }
    }

    private void generateRandom(Integer t) {
        linesAmount = t;
        System.out.println("[DEBUG] Generate [" + linesAmount + "] random lines");
    }

    private void writeCollectionToFile(String t) {
        System.out.println("[DEBUG] Try write sorted collection to file [" + t + "]");
    }
    
    private void showElement(Integer t) {
        System.out.println("[DEBUG] Show repetitions of element [" + t + "]");
    }
}
