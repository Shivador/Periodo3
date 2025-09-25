package pmd.listaex01.ex3;

import pmd.listaex01.ex2.Conta;

public class Banco{
    private Conta [] contas;
    private int qtdContas;

    public Banco(){
        contas = new Conta[10];
        qtdContas = 0;
    }

    public Conta[] getContas(){
        return contas;
    }

    public void cadastrarContas(Conta conta){
        contas[qtdContas++] = conta;
    }


}