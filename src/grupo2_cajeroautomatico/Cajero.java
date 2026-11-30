/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cajero;
import java.util.Scanner;
import java.util.ArrayList;
public class Cajero {
    public static ArrayList<Registro> registrar = new ArrayList<>();
    private static double saldo = 1000000;
    static String tipo;
    static int numero = 0;
    static boolean salir = false;

    public static double getsaldo(){
    return saldo;
    }
    
    public static boolean setsaldo(double sal){
    boolean exito = false;
    if(sal >= 0 ){
    saldo = sal;
    exito = true;
    }
    return exito;
    }
    
    public static int Menu(){
     Scanner sc = new Scanner(System.in);
     
     System.out.println("===BIENVENIDO===");
   
       
        System.out.println("1.Consultar saldo");
        System.out.println("2.Retirar efectivo");
        System.out.println("3.Consignar efectivo");
        System.out.println("4.Historial");
        System.out.println("5.Salir");
        
         System.out.println("introduse el numero de la opcion :");
         int opcion = sc.nextInt();
        return opcion;
    }
    
    public static void Consultarsal(){ 
        System.out.println(getsaldo());
    }
    
    
    public static void Retirar(Scanner sc){
        System.out.println("Ingrese el monto a retirar: ");
        double monto = sc.nextDouble();
        
        if(monto < getsaldo()){
        double operacion = (getsaldo() - monto);
        setsaldo(operacion);
        if (setsaldo(operacion) == true){
            System.out.println("RETIRO EXITOSO");
            numero = numero + 1;
            tipo = "RETIRO";
            Registro transacion = new Registro(numero,tipo,monto);
            registrar.add(transacion);
        }
        else{System.out.println("EL RETIRO FALLO");}
        
        }
             
    }
    
     public static void Ingresar(Scanner sc){
        
        System.out.println("Ingrese el monto a consignar: ");
        double monto = sc.nextDouble();
        
        if(monto > 0){
        double operacion = (getsaldo() + monto);
        setsaldo(operacion);
        if (setsaldo(operacion) == true){
            System.out.println("CONSIGNACION EXITOSA");
            numero = numero + 1;
            tipo = "CONSIGNACION";
            Registro transacion = new Registro(numero,tipo,monto);
            registrar.add(transacion);
        }
        else{System.out.println("CONSIGNACION FALLIDA");}
        
        }
             
    }
    
   public static void Historial(){
       System.out.println(registrar);
   }
    
   public static void Salir(){
   salir = true;
   }
    
    

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
     int opcion;
       do {opcion = Menu();
        switch (opcion) {
            case 1 -> Consultarsal();
            case 2 -> Retirar(sc);
            case 3 -> Ingresar(sc);
            case 4 -> {
                if(!registrar.isEmpty()){
                    Historial();
                }
            }
            case 5 -> Salir();     
            default -> throw new AssertionError();
        }}while(salir == false);
    }
    
}
