

package com.heranca;

public class Moto extends Automovel{

    public Moto(String modelo){
        super(modelo);
    }

    @Override
    public void ligarMotor(){
        System.out.println(modelo+ " ligou o motor (MOTO)");
    }

    @Override
    public void frear(){
        System.out.println(modelo+ " freou como uma MOTO");
    }
}
