
package edu.uniempresarial;

import java.util.Scanner;


public class MAIN {
    
    public static void main(String[] args) {
        
       Scanner sc =new Scanner(System.in);
  
     
        CalculadoraModelo mimodelo =new CalculadoraModelo();
        CalculadoraVista mivista = new CalculadoraVista(sc);
       CalculadoraControlador micontrolador  = new CalculadoraControlador(mimodelo,mivista);
       
       
       
       
       micontrolador.iniciar();
        
 }
            
 }
   
