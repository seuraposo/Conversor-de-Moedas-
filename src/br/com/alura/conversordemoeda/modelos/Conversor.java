package br.com.alura.conversordemoeda.modelos;

public class Conversor {

    /*
    Classe que recebe um valor e multiplica pelo valor da moeda.
    */
    private double valor;
    private double valorMoeda;


    public Conversor(double valor, double valorMoeda){
        this.valor = valor;
        this.valorMoeda = valorMoeda;
    }

    public double getValor() {
        return valor;
    }

    public double getValorMoeda() {
        return valorMoeda;
    }

    public double converter(){
        double v = getValor() * getValorMoeda();

        return v;

    }

}
