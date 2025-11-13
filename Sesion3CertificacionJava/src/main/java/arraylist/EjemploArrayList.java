
package arraylist;

import java.util.ArrayList; // integracion de libreria arraylist

public class EjemploArrayList { // inicia clase

    public static void main(String[] args) { // inicia main
        // declaración de array list para almacenar
        ArrayList <Integer> listCantidadProd= new ArrayList<>();
        //agregando elementos de array list
        listCantidadProd.add(100);
        listCantidadProd.add(10);
        listCantidadProd.add(5);
        listCantidadProd.add(300);
        
        // imprimir valores del arraylist
        
        for (Integer integer : listCantidadProd) {
            
            System.out.println("Cantidad Producto es: "+ integer);
        }
        // metodos de array list
        System.out.println("Cantidad de elementos en el Arraylist: "+listCantidadProd.size());
        System.out.println("Borrar la cantidad de elementos en el Arraylist: "+listCantidadProd.remove(0)); /*
                en el remove tienes que declarar la casilla donde tienes que eliminar 
        */
        for (Integer integer : listCantidadProd) {
            
            System.out.println("Cantidad Producto es: "+ listCantidadProd.size());
        }
        
    } // termina main
    
    
} // termina clase
