package com.mycompany.astonmoduleone.model.interfaces;

import com.mycompany.astonmoduleone.data.OutRecord;

public interface Reader<T> {
    OutRecord<T[]> readFile(int count, String path);
}
