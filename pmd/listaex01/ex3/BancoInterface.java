package pmd.listaex01.ex3;

import java.util.Scanner;
import pmd.listaex01.ex2.Conta;
import pmd.listaex01.ex2.ContaInterface;

public class BancoInterface{
    private Banco banco;

    public BancoInterface(Banco banco){
        this.banco = banco;
    }

    public void menu(Scanner scn){
        while(true){

            System.out.print("\n0 - SAIR\n1 - ABRIR CONTA\n2 - ACESSAR CONTA\nINFORME A SUA OPÇÃO: ");
            int op = scn.nextInt();

            switch (op) {
                case 0:
                    return;
            
                case 1:
                    System.out.print("\nDigite o numero e o saldo da conta: ");
                    Conta conta = new Conta(scn.nextInt(), scn.nextDouble());
                    banco.cadastrarContas(conta);
                    break;

                case 2:
                    System.out.print("\nInforme o número da conta: ");
                    int numero = scn.nextInt();
                    for(Conta c: banco.getContas()){
                        if(c.getNumero() == numero){
                            ContaInterface.menu(c, scn);
                            break;
                        }
                    }
            }
        }
    }
}