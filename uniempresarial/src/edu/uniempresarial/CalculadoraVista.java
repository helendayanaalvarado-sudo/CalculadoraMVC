
package edu.uniempresarial;

import java.util.Scanner;


public class CalculadoraVista {
        private Scanner sc;
    

    public CalculadoraVista(Scanner sc) {
        this.sc = sc;
    }
        
    public void  mostrarMensaje(String mensaje){
 
 
     System.out.println(mensaje);
     }
    
    public  int LeerEntero(String mensaje){
 
     System.out.println(mensaje);
 
     while(! sc.hasNextInt()){
         System.out.println("Valor invalido. Intente de nuevo");
         sc.next();
     }
        return  sc.nextInt();
 }
 
    public int mostrarMenuLeerOpcion(){
        System.out.println("\n=== MENU CALCULADORA MVC ===");
        System.out.println("1.suma");
        System.out.println("2.restar");
        System.out.println("3.multiplicar");
        System.out.println("4.dividir");
        System.out.println("5.salir");
        System.out.println("Elige su opcion");
        
        while(! sc.hasNextInt()){
         System.out.println("Valor invalido. Intente de nuevo");
         sc.next();
     }
        return  sc.nextInt();
    }
    
    public void mostrarResultado(int resultado) {
        System.out.println("Resultado:"+ resultado);
        
    }
    
    
    
    
    }
    



