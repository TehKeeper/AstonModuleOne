package com.mycompany.astonmoduleone.model.FileIO.Input;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.data.OutRecord;
import com.mycompany.astonmoduleone.model.interfaces.BusCollectionStrategys;
import com.mycompany.astonmoduleone.model.interfaces.Validator;
import com.mycompany.astonmoduleone.model.logic.validator.BusValidator;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TextFileReader implements BusCollectionStrategys {
    private final Validator<Bus> validator;

    public TextFileReader() {
        this.validator = new BusValidator();
    }
    public TextFileReader(String separator) {
        this.validator = new BusValidator(separator);
    }
    public TextFileReader(Validator<Bus> validator) {
        this.validator = validator;
    }

    @Override
    public OutRecord<Bus[]> getCollectionRecord(int maxCount, String... paths) {
        if (maxCount <= 0) {
            System.out.println("amount должен быть >= 0. Текущее значение: " + maxCount);
            return invalidResult();
        }
        if (paths == null || paths.length == 0) {
            System.out.println("Путь не должен быть пустым.");
            return invalidResult();
        }

        List<Bus> result = new ArrayList<>();
        for (String path : paths) {
            if (result.size() >= maxCount) break;
            if (path == null || path.isEmpty()) continue;

            try {
                List<Bus> buses = readFile(path);
                buses.stream().limit(maxCount - result.size()).forEach(result::add);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Ошибка обработки файла " + path + ": " + e.getMessage());
            }
        }

        if (result.isEmpty()) {
            System.out.println("Массив автобусов пуст.");
            return invalidResult();
        }

        return new OutRecord<>(true, result.toArray(new Bus[0]));
    }

    private List<Bus> readFile(String path) {
        List<String> lines;
        try {
            lines = Files.readAllLines(Path.of(path), StandardCharsets.UTF_8);
        } catch (NoSuchFileException e) {
            throw new IllegalArgumentException("Файл не существует: " + path, e);
        } catch (IOException e) {
            throw new IllegalStateException("Ошибка чтения файла: " + path, e);
        }

        List<Bus> validBuses = new ArrayList<>();
        for (String line : lines) {
            if (line.isBlank()) continue;

            OutRecord<Bus> validBus = validator.validate(line);
            if (validBus.result()) {
                validBuses.add(validBus.outValue());
            }
        }

        return validBuses;
    }

    private OutRecord<Bus[]> invalidResult() {
        return new OutRecord<>(false, new Bus[]{new Bus(0, "", 0)});
    }
}
