package com.guru99;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransferServiceTest {

    TransferService service = new TransferService();

    @Test
    void transferenciaExitosa() {
        double nuevoBalance = service.transfer(1000, 200);
        assertEquals(800, nuevoBalance);
    }

    @Test
    void errorFondosInsuficientes() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.transfer(100, 200);
        });
    }
}
