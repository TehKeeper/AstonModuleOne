package com.mycompany.astonmoduleone.model.interfaces;

import com.mycompany.astonmoduleone.data.OutRecord;

public interface Validator<T> {
    OutRecord<T> validate(String data);
}
