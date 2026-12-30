package com.mycompany.astonmoduleone.model.logic.validator;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.data.OutRecord;
import com.mycompany.astonmoduleone.model.interfaces.Validator;

import java.util.regex.Pattern;

public class BusValidator implements Validator<Bus> {
    private final String separator;
    private final boolean isLoggingEnabled;

    public BusValidator() {
        this(" ", true);
    }
    public BusValidator(String separator) {
        this(separator, true);
    }
    public BusValidator(String separator, boolean isLoggingEnabled) {
        this.separator = separator;
        this.isLoggingEnabled = isLoggingEnabled;
    }

    @Override
    public OutRecord<Bus> validate(String line) {
        if (line == null || line.isBlank()) {
            log("Строка для валидации не должна быть пустой.");
            return invalid();
        }

        String[] parts = line.split(Pattern.quote(separator));
        if (parts.length != 3) {
            log("Строка должна была разделиться на 3 элемента, получено: " + parts.length);
            return invalid();
        }

        int number;
        int mileage;
        try {
            number = Integer.parseInt(parts[0].trim());
            mileage = Integer.parseInt(parts[2].trim());
        } catch (NumberFormatException e) {
            log("Не получилось преобразовать String в int: " + e.getMessage());
            return invalid();
        }
        String model = parts[1].trim();

        Bus bus;
        try {
            bus = Bus.BusBuilder.builder()
                    .setNumber(number)
                    .setModel(model)
                    .setMileage(mileage)
                    .build();
            log("Строка успешно прошла валидацию.");
            return new OutRecord<>(true, bus);
        } catch (IllegalArgumentException e) {
            log("Ошибка валидации: " + e.getMessage());
            return invalid();
        }
    }

    private void log(String message) {
        if (isLoggingEnabled) {
            System.out.println(message);
        }
    }

    private OutRecord<Bus> invalid() {
        return new OutRecord<>(false, new Bus(0, "", 0));
    }
}
