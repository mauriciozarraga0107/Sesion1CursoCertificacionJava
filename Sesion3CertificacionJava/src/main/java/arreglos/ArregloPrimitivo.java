
package arreglos; // paquete 

public class ArregloPrimitivo { // inicia clase 
    public static void main(String[] args) { // inicia main para copilar y ejecutar programa
        // declaracion de arreglo unidimensional n columnas
        int arregloProducto[]= {100,10,400,5,30}; // solo lleva solo una fila
        int arreglobidimensional[][]= {{5,4}, // primera fila, dos columnas
                                           {5,4}, // segunda fila, dos columnas
                                           {7,9}};// tercera fila, dos columnas
        
            
            char arreglobidimensionalChar[][]= {{'a','J'},{'O','P'}};
        // para imprimir los valores del arreglo que se necesitar
        for (int i = 0; i < 5; i++) { // inicia for
            
            
                                           
            System.out.println("La cantidad de producto es: "+arregloProducto[i]);
            
            
        } // termina for para imprimir
        for (int i = 0; i < 3; i++) { // for para filas
            for (int j = 0; j < 2; j++) { // for para columnas
                System.out.println("Valores de arreglo bidimensional :"+arreglobidimensional[i][j]);
            }
        }
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.println("Valores de arreglo bidimensionar char : "+arreglobidimensionalChar[i][j]);
                
      
            }
            
        }
        
    }// termina main para copilar y ejecutar programa
} // termina clase 
