
package elementosjava;
import java.util.Scanner; // Para guardar valores en memoria y identifica cualquier tipo de dato.
public class Sueldo { // inicia  clase- programa
    public static void main(String[] args) { // inicia main
        
        // declaracion de variables indefinidas esperar valor
        String NombreTrabajador;
        int días;
        float sueldoDiario;
        // realizar un objeto escanner para almacenar cualquier valor
        Scanner entradaDato = new Scanner(System.in);
        System.out.println("Nomina Zarraga Sanchez\nCaptura nombre empleado: \n");
        NombreTrabajador=entradaDato.nextLine();// almacena un nombre string con espacio
        System.out.println("Captura días laborados: \n");
        días= entradaDato.nextInt(); //almacena dias en numero entero
        System.out.println("Captura suldo diario: \n");
        sueldoDiario = entradaDato.nextFloat(); //almacena sueldo diario en decimal 
        // realizar operacion de sueldo total
         float SueldoTotal= días*sueldoDiario;
         System.out.println("Nomina Recibo \n"
                            +"\nNombre Trabajador: "+ NombreTrabajador
                            + "\nDías Laborados: "+ días
                            + "\nSueldo diario: "+sueldoDiario
                            + "\nSueldo Total: "+ SueldoTotal);
 
    }
    
}
