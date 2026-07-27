/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grupo2_cajeroautomatico;

/** Grupo 2
 *
 * 
 */
public class Grupo2_CajeroAutomatico {

    public static void main(String[] args) {
        int saldo =1000000;
        int opciones;

        
        do {   
System.out.println("------------------MENU----------------------------");
        System.out.println("Opcion 1: Mostrar saldo actual");
        System.out.println("Opcion 2: Retirar ");
        System.out.println("Opcion 3: Consignar");
        System.out.println("Opcion 4: Consultar Historial");
        System.out.println("Opcion 5: Salir");
        System.out.println("¿Que opcion desea realizar?: ");
        opciones = sc.nextInt();
        
        sc.nextLine();

        switch (opciones) {
            case 1:
                System.out.println("Su saldo actual es de : " + saldo);
                historial.add("Su saldo actual es: " + saldo);
                break;
                
            case 2:
                System.out.println("Ingrese saldo a retirar: ");
                int salretirar = sc.nextInt();
                
                if (salretirar>saldo) {
                    System.out.println("Fondos insuficientes");
                    
                } else {
                    saldo = saldo-salretirar;
                    System.out.println("Su saldo actual es de:" + saldo );
                    historial.add("Saldo retirado: " + salretirar);
                    
                }
                
                
                break;
                
            case 3:
                System.out.println("Ingrese el numero de su cuenta: ");
                int cuenta = sc.nextInt();
                
                System.out.println("Ingrese el dinero a consignar");
                int consignado = sc.nextInt();
                
                
                if (consignado<=0) {System.out.println("Numero invalido");
                } 
                else { saldo = saldo + consignado ;
                    System.out.println("Su total es: " + saldo);
                historial.add("El dinero consignado a la cuenta " + cuenta + " es de: $" + consignado);
                
                }
                break;
                
            case 4: if (historial.size()==0) {System.out.println("No hay transaciones");
                }
            else {
                for (String movimientos : historial) { System.out.println(movimientos);    
                }
                }
                break;
                
            case 5: System.out.println("Programa finalizado");
            break;
            
            default:
                System.out.println("Opcion invalida");

        }
        } while (opciones!=5);
    

    }

    
}
