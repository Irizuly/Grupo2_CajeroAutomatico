/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cajero.pkg2;
import java.util.ArrayList;
import java.util.Scanner;

public class Cajero2 {
static double saldo = 1000000;

public static ArrayList<String> registros = new ArrayList<>();


public static void mostrar(){
    System.out.println("su saldo actual es: " + saldo);
}

public static void retirar(){
    Scanner sc = new Scanner(System.in);
    System.out.println("ingrese el monto a retirar");
    double monto = sc.nextDouble();
    
    if (monto < saldo){
    saldo = saldo - monto;
    System.out.println("tu saldo actual es: " + saldo);
    }
    else{
        System.out.println("Fondos Insuficientes");
    }
    
    registros.add("Tipo de transacion: retiro"
            + "valor :" + monto);
    
}

public static void consignar(){
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Ingrese el numero de cuenta");
    int cuenta = sc.nextInt();
    
    System.out.println("ingrese el monto a consignar");
    double monto = sc.nextDouble();
    
    if (monto > 0){
    saldo = saldo + monto;
    System.out.println("tu saldo actual es: " + saldo);
    }
    else{
        System.out.println("No se puede continuar con la transacion");
    }
    
      registros.add("Tipo de transacion: consignacion"
            + "valor :" + monto);
}

public static void historial(){

    System.out.println("Tu historial es: " + registros);

}






    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     
     int opcion;
     do{
        System.out.println("===MENU===");
        System.out.println("1.Consultar saldo");
        System.out.println("2.Retirar saldo");
        System.out.println("3.Consignar saldo");
        System.out.println("4.Mostrar historial");
        System.out.println("5.Salir");
        System.out.println("Ingresa la opcion: ");
        opcion = sc.nextInt();
        
      switch(opcion){
          case 1 -> mostrar();
          case 2 -> retirar();
          case 3 -> consignar();
          case 4 -> historial();
    }
      
    }while(opcion != 5);
    
}
}
