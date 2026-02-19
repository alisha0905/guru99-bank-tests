package com.guru99;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    CustomerService service = new CustomerService();

    @Test
    void crearClienteCorrectamente() {
        String resultado = service.createCustomer("Ana");
        assertEquals("Cliente creado correctamente", resultado);
    }

    @Test
    void errorCuandoNombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.createCustomer("");
        });
    }
}
