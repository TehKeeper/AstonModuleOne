package com.mycompany.astonmoduleone.model.interfaces;

import com.mycompany.astonmoduleone.data.Bus;
import com.mycompany.astonmoduleone.data.OutRecord;

import java.io.IOException;

public interface BusFileWriter {
    void write(String path, OutRecord<Bus[]> buses) throws IOException;
}
