package com.mycompany.astonmoduleone.model.logic.validator;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.data.OutRecord;
import com.mycompany.astonmoduleone.model.interfaces.Validator;

import java.util.regex.Pattern;

public class BusValidator implements Validator<Bus> {
    private final String separator;

    public BusValidator() {
        this.separator = " ";
    }
    public BusValidator(String separator) {
        this.separator = separator;
    }

    @Override
    public OutRecord<Bus> validate(String line) {
        if (line == null || line.isEmpty()) {
            return invalid();
        }

        String[] parsedLines = line.split(Pattern.quote(separator));
        if (parsedLines.length != 3) {
            return invalid();
        }

        int number;
        int mileage;

        try {
            number = Integer.parseInt(parsedLines[0].trim());
            mileage = Integer.parseInt(parsedLines[2].trim());
        }  catch (NumberFormatException e) {
            return invalid();
        }

        String name =  parsedLines[1].trim();
        return new OutRecord<>(true, new Bus(number, name, mileage));
    }

    private OutRecord<Bus> invalid() {
        return new OutRecord<>(false, new Bus(0, "", 0));
    }
}
