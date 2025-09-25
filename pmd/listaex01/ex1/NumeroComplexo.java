package pmd.listaex01.ex1;

public class NumeroComplexo{
    private double a, b;
    
    public NumeroComplexo(){
        this.a = 0.0;
        this.b = 0.0;
    }

    public NumeroComplexo(double a, double b){
        this.a = a;
        this.b = b;
    }
    
    public NumeroComplexo soma(NumeroComplexo z){
        NumeroComplexo x = new NumeroComplexo();
        x.a = this.a + z.a;
        x.b = this.b + z.b;

        return x;
    }

    public NumeroComplexo produto(NumeroComplexo z){
        return new NumeroComplexo(this.a * z.a - this.b * z.b, this.b * z.a + this.a * z.b);

    }

    public NumeroComplexo conjugado(){
        return new NumeroComplexo(a, -b);        
    }

    public String toString(){
        return a + "+" + b + "i";
    }


    
}