package com.guru99;

public class CustomerService {

    public String createCustomer(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Nombre requerido");
        }
        return "Cliente creado correctamente";
    }
}
