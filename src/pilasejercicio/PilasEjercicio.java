package pilasejercicio;

public class PilasEjercicio {

    public static void main(String[] args) {

        PilaEspecializada<Integer> pila = new PilaEspecializada();

        System.out.println("La pila no contiene valores " + pila.estaVacia());
        System.out.println("Agregando 5 valores: ");
        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);
        pila.push(50);
        pila.mostrarPila();

        System.out.println("\nTamanio de la pila: " + pila.getTamanio());

        System.out.println("\nElemento en la cima: " + pila.peek());

        int valorEliminar = pila.pop();
        System.out.println("\nEliminando el valor de la cima: "+valorEliminar);
        
        System.out.println("Nueva pila: ");
        pila.mostrarPila();
        System.out.println("Nuevo tamanio de la pila: "+pila.getTamanio());
        
    }
}