package edu.uniempresarial;

public class CalculadoraControlador {

    private CalculadoraModelo modelo;
    private CalculadoraVista vista;

    public CalculadoraControlador(CalculadoraModelo modelo, CalculadoraVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {

        boolean salir = false;

        vista.mostrarMensaje("Bienvenidos a la calculadora MVC");

        while (!salir) {
            int opcion = vista.mostrarMenuLeerOpcion();
            switch (opcion) {
                case 1:
                    RealizarOpercionSuma();   
                    break;
                case 2:
                    RealizarOpercionResta();  
                    break;
                case 3:
                    RealizarOpercionMulti();  
                    break;
                case 4:
                    RealizarOpercionDivision();  
                    break;
                case 5:
                    vista.mostrarMensaje("Saliendo.....");
                    salir = true;
                    break;
                default:
                    vista.mostrarMensaje("Opcion invalida, ingrese otro valor");
            }
        }
    }

    private void RealizarOpercionSuma() {
        int n1 = vista.LeerEntero("Ingrese el valor para el numero 1");
        int n2 = vista.LeerEntero("Ingrese el valor para el numero 2");

        modelo.setNumero1(n1);
        modelo.setNumero2(n2);  

        int resultado = modelo.Sumar();
        vista.mostrarResultado(resultado);
    }

    private void RealizarOpercionResta() {
        int n1 = vista.LeerEntero("Ingrese el valor para el numero 1");
        int n2 = vista.LeerEntero("Ingrese el valor para el numero 2");

        modelo.setNumero1(n1);
        modelo.setNumero2(n2);  

        int resultado = modelo.Restar();
        vista.mostrarResultado(resultado);
    }

    private void RealizarOpercionMulti() {
     int n1 = vista.LeerEntero("Ingrese el valor para el numero 1");
        int n2 = vista.LeerEntero("Ingrese el valor para el numero 2");

        modelo.setNumero1(n1);
        modelo.setNumero2(n2);  

        int resultado = modelo.multiplicar();
        vista.mostrarResultado(resultado);
    }

    private void RealizarOpercionDivision() {
     int n1 = vista.LeerEntero("Ingrese el valor para el numero 1");
        int n2 = vista.LeerEntero("Ingrese el valor para el numero 2");

        modelo.setNumero1(n1);
        modelo.setNumero2(n2);  

        int resultado = modelo.dividir();
        vista.mostrarResultado(resultado);
    }
}