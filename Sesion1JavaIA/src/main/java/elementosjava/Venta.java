package elementosjava;

public class Venta { // inicio clase /programa
    public static void main(String[] args) {
        
        //Declaracion de  Variables iniciadad 
        int Codigo =111;
        String NombreProducto = "doritos";
        Double Precio = 15.5;
        int Cantidad = 20;
        // proceso de operacion
        
        double venta = Precio*Cantidad;
        // salida con concatenacion es unir 
        System.out.println("Punto de venta\n"
                +"\nCodigo Producto:" +Codigo
                +"\nNombre de Producto:" + NombreProducto
                +"\nPrecio Producto:" + Precio
                +"\nCantidad: " +Cantidad
                +"\nVenta:" +venta);
        
        
        
        
    } // termina main para ejecutar prog
} // termina clase- programa
