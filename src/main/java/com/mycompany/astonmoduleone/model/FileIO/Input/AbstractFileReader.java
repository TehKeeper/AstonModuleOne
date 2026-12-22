package com.mycompany.astonmoduleone.model.FileIO.Input;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.data.OutRecord;
import com.mycompany.astonmoduleone.model.interfaces.Reader;
import com.mycompany.astonmoduleone.model.interfaces.Validator;
import com.mycompany.astonmoduleone.model.logic.validator.BusValidator;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractFileReader implements Reader<Bus> {
    private final Validator<Bus> validator;

    public AbstractFileReader() {
        this.validator = new BusValidator();
    }
    public AbstractFileReader(String separator) {
        this.validator = new BusValidator(separator);
    }
    public AbstractFileReader(Validator<Bus> validator) {
        this.validator = validator;
    }

    protected OutRecord<Bus> validate(String line) {
        return validator.validate(line);
    }

    @Override
    public OutRecord<Bus[]> readFile(int amount, String path) {
        if (path == null || path.isEmpty()) {
            System.out.println("Путь не должен быть пустым.");
            return invalidResult();
        }

        if (!Files.exists(Path.of(path))) {
            System.out.println("Файл не существует: " + path);
            return invalidResult();
        }

        List<String> lines;
        try {
            lines = readLines(path);
        } catch (Exception e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return invalidResult();
        }

        List<Bus> validBuses = new ArrayList<>();
        for (String line : lines) {
            if (line == null || line.trim().isEmpty()) {
                continue;
            }

            OutRecord<Bus> validBus = validate(line);
            if (validBus.result()) {
                validBuses.add(validBus.outValue());
                if (validBuses.size() == amount) {
                    break;
                }
            }
        }

        if (validBuses.isEmpty()) {
            System.out.println("Не удалось собрать ни одного валидного объекта.");
            return invalidResult();
        }

        return new OutRecord<>(true, validBuses.toArray(new Bus[0]));
    }

    protected abstract List<String> readLines(String path);

    private OutRecord<Bus[]> invalidResult() {
        OutRecord<Bus[]> result = new OutRecord<>(false, new Bus[1]);
        result.outValue()[0] = new Bus(0, "", 0);
        return result;
    }
}
