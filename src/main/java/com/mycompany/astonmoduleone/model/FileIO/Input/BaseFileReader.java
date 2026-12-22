package com.mycompany.astonmoduleone.model.FileIO.Input;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.data.OutRecord;
import com.mycompany.astonmoduleone.model.interfaces.Reader;
import com.mycompany.astonmoduleone.model.interfaces.Validator;
import com.mycompany.astonmoduleone.model.logic.validator.BusValidator;

import java.util.List;

public abstract class BaseFileReader implements Reader<Bus> {
    private final Validator<Bus> validator;

    public BaseFileReader() {
        this.validator = new BusValidator();
    }
    public BaseFileReader(String separator) {
        this.validator = new BusValidator(separator);
    }
    public BaseFileReader(Validator<Bus> validator) {
        this.validator = validator;
    }

    protected OutRecord<Bus> validate(String line) {
        return validator.validate(line);
    }

    @Override
    public OutRecord<Bus> readFile(int count, String path) {
        if (path.isEmpty()) {
            System.out.println("Путь не должен быть пустым.");
            return new OutRecord<Bus>(false, new Bus(0, "", 0));
        }

        List<String> lines = readLines(count, path);
        return null;
    }

    protected abstract List<String> readLines(int count, String path);
}
