/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import com.mycompany.astonmoduleone.data.*;
import com.mycompany.astonmoduleone.model.logic.collectionGenerators.BusRandomGenerator;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 *
 * @author lexme
 */
public class BusRandomGeneratorTest {
    @Test
    public void getCollectionIfEmpty(){
        BusRandomGenerator randGen = new BusRandomGenerator();

        OutRecord<Bus[]> record = randGen.getCollectionRecord(0);

        assertFalse(record.result()); 
        assertEquals(0, record.outValue().length);
    }
    
    @Test
    void getCollectionRecord_whenAmountIsPositive_returnsRequestedLength() {
        BusRandomGenerator randGen = new BusRandomGenerator();

        OutRecord<Bus[]> record = randGen.getCollectionRecord(5);

        for (int i = 0; i < record.outValue().length; i++) {
            System.out.println(record.outValue()[i]);
        }
        
        assertTrue(record.result());
        assertNotNull(record.outValue());
        assertEquals(5, record.outValue().length);
    }
}
