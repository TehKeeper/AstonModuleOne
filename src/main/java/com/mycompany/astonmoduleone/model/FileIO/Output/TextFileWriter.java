package com.mycompany.astonmoduleone.model.FileIO.Output;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.data.OutRecord;
import com.mycompany.astonmoduleone.model.interfaces.BusFileWriter;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class TextFileWriter implements BusFileWriter {

    @Override
    public void write(String path, OutRecord<Bus[]> buses) throws IOException {
        if (path == null || path.isBlank()) {
            throw new IllegalArgumentException("Путь к файлу некорректен.");
        }
        if (buses == null) {
            throw new IllegalArgumentException("Массив автобусов не должен быть null.");
        }
        if (!buses.result()) {
            throw new IllegalArgumentException("Невалидный массив автобусов.");
        }
        if (buses.outValue() == null || buses.outValue().length == 0) {
            throw new IllegalArgumentException("Размер массива не должен быть равен 0.");
        }

        Path targetPath = Path.of(path);

        try (BufferedWriter bw = Files.newBufferedWriter(targetPath, StandardCharsets.UTF_8, Files.exists(targetPath) ? StandardOpenOption.APPEND : StandardOpenOption.CREATE_NEW)) {
            for (Bus bus : buses.outValue()) {
                if (bus == null) {
                    continue;
                }
                bw.write(bus.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Ошибка во время записи в файл: " + path, e);
        }
    }
}
