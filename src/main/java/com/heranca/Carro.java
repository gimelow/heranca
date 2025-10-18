package com.heranca;

//carro eh um automovel
//tem atributo de automovel
//comportamentos de automovel

public class Carro extends Automovel{

    public Carro(String modelo){
        super(modelo);
    }

    @Override
    public void ligarMotor(){
        System.out.println(modelo+ " ligou o motor (CARRO)");
    }


    @Override
    public void frear(){
        System.out.println(modelo+ " freou como um CARRO");
    }

}
