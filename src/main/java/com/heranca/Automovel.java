
package com.heranca;

public abstract class Automovel implements Veiculo {

    protected String modelo;
    protected int velocidade;

    public Automovel(String modelo){
        this.modelo = modelo;
        this.velocidade = 0;
    }

    public void status(){
        System.out.println("modelo: " +modelo+" esta na velocidade " + velocidade +"km/h");
    }

    @Override
    public void acelerar(){
        velocidade+= 5;
        System.out.println(modelo+ " acelerou (modo automatico) em " +velocidade+ "km/h");
    }

    public void acelerar(int incremento){
        velocidade+= incremento;
        System.out.println(modelo+ " acelerou (modo manual) em " +incremento+ "km/h");
    }

    public void frearA(){
        velocidade -=5;
        if (velocidade < 0) velocidade = 0;
       System.out.println(modelo+ " freou, velocidade: " +velocidade+ "km/h");
    }

    @Override
    public abstract void ligarMotor();

    //metodo para exemplificar comportamento unico em carro e moto
    @Override
    public abstract void frear();

    

}
