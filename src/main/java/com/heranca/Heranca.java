

package com.heranca;

public class Heranca {

    public static void main(String[] args) {

        Carro carro1 = new Carro("fusca");
        Moto moto1 = new Moto("ninja 400");


        carro1.ligarMotor();
        carro1.acelerar();
        carro1.acelerar(20); // sobrecarga
        carro1.status();
        carro1.frear();
        
        moto1.ligarMotor();
        moto1.acelerar();
        moto1.acelerar(35); // sobrecarga
        moto1.status();
        moto1.frear();


    }
}
