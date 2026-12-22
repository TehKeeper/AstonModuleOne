package com.mycompany.astonmoduleone.model.FileIO.Input;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.model.interfaces.Validator;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TextFileReader extends AbstractFileReader {
    public TextFileReader() {
        super();
    }
    public TextFileReader(String separator) {
        super(separator);
    }
    public TextFileReader(Validator<Bus> validator) {
        super(validator);
    }

    @Override
    protected List<String> readLines(String path) {
        List<String> result = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                result.add(line);
            }
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("Файл не существует: " + path, e);
        } catch (IOException e) {
            throw new IllegalStateException("Ошибка чтения файла: " + path, e);
        }

        return result;
    }
}
