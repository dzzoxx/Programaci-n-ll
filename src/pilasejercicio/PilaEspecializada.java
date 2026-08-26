package pilasejercicio;

import java.util.EmptyStackException;

public class PilaEspecializada<T> {
    private Nodo<T> tope;
    private int tamanio;
    
    
    
    public PilaEspecializada(){
    this.tope = null;
    this.tamanio = 0;    
    }
    
    public boolean estaVacia(){
        return this.tope == null;
        
    }

    public int getTamanio() {
        return this.tamanio;
    }
    public void push(T elemento){
        Nodo<T> nuevoNodo = new Nodo<>(elemento);
        nuevoNodo.setSiguiente(this.tope);
        this.tope = nuevoNodo;
        this.tamanio++;
    }
        public T pop(){
            if (estaVacia()) {
                throw new EmptyStackException();   
            }
            T datoExtraido = this.tope.getDato();
            this.tope = this.tope.getSiguiente();
            this.tamanio--;
            return datoExtraido; 
        }
        public T peek(){
            if (estaVacia()) {
                throw new EmptyStackException();
                
            }
            
            return this.tope.getDato();
            
        }
        public void mostrarPila(){
            if (estaVacia()) {
                System.out.println("La pila se encuentra vacia []");
                return;
            }
            System.out.println("\n--- Estado de la pila (cima -> base) ---");
            Nodo<T> auxiliar = this.tope;
            while (auxiliar !=null) {                
                System.out.println("| "+auxiliar.getDato()+" |");
                auxiliar = auxiliar.getSiguiente();
            }
            System.out.println("--------------------------------------");
        }
        
        
    }
   

