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

    public UserConsoleView() {
        commandChain = new SingleKeyCommand("exit", () -> {
            exitCodeAccepted = true;
        });

        commandChain
                .then(new SingleKeyCommand("help", this::helpMessage))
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

    private boolean readFromFile(String command) {
        String[] split = command.split(" ");
        if (!split[0].equals("read")) {
            return false;
        }

        if (split.length != 3) {
            wrongCommandMessage();
            return false;
        }

        return true;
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
        startMessage();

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

    private void startMessage() {
        System.out.println("Для создания коллекции введите: ");
        System.out.println(" ● read [количество элементов] [путь к файлу] для чтения из файла");
        System.out.println(" ● manual [количество элементов] для ручного ввода");
        System.out.println(" ● rand [количество элементов] для создания случайной коллекции");
        System.out.println("help для помощи");
    }

    private void helpMessage() {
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
}
