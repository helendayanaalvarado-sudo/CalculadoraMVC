
package edu.uniempresarial;

public class CalculadoraModelo {
    private int numero1;
    private int numero2;

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    public void setNumero2(int numero2) {
        this.numero2 = numero2;
    }
    
    public int Sumar(){
        return numero1+numero2;
    }    
    
     public int Restar(){
        return numero1-numero2;
    } 

    int multiplicar() {
     return numero1*numero2;
    }

    int dividir() {
      return numero1/numero2;
    }
     
     
    
    
}
