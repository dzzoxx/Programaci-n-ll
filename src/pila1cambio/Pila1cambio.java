package pila1cambio;
import java.util.Scanner;
public class Pila1cambio {
public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        pilaEspecializada<Integer> pila = new pilaEspecializada<>();
        pilaEspecializada<Integer> nuevaPila = new pilaEspecializada<>();
        pilaEspecializada<Integer> auxiliar = new pilaEspecializada<>();
        int numero;
        System.out.println("Ingrese 6 datos");
      for (int i = 0; i < 6; i++) {
          System.out.print("Ingrese el valor "+(i+1)+": ");
          numero = lector.nextInt();
          lector.nextLine();
          pila.push(numero);
              //Guardamos el dato temporalmente 
            auxiliar.push(numero);
    }
        System.out.println("Pila original");
         pila.mostrarPila();
        // Sacamos los 6 datos
       for (int posicion = 6; posicion >= 1; posicion--) {
            numero = pila.pop();
            // Guardar solamente las posiciones pares
            if (posicion % 2 == 0) {
                nuevaPila.push(numero);
            }
        }
        System.out.println("\nNueva pila:");
        nuevaPila.mostrarPila();
  
        System.out.println("Pila restaurada: ");
        auxiliar.mostrarPila();
    }
}
