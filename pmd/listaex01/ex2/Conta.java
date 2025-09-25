package pmd.listaex01.ex2;

public class Conta{

    private int numero;
    private double saldo;

    public Conta(){
        this.numero = 0;
        this.saldo = 0;
    }

    public Conta(int numero, double saldo){
        this.numero = numero;
        this.saldo = saldo;
    }

    public int getNumero(){
        return this.numero;
    }

    public double getSaldo(){
        return this.saldo;
    }

    public void setNumero(int numero){
        this.numero = numero;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

}