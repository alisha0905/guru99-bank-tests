package com.guru99;

public class TransferService {

    public double transfer(double balance, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Monto inválido");
        }
        if (balance < amount) {
            throw new IllegalArgumentException("Fondos insuficientes");
        }
        return balance - amount;
    }
}
