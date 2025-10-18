import java.util.ArrayList;

//PILA QUE ALMACENA LAS EVALUACIONES OBTENIDAS DE LAS EXPRESIONES POSTFIJAS
public class PilaEntera {
    //SE IMPLEMENTE UN ARRAYLIST PARA GENERAR UN COMPORTAMIENTO DINAMICO DE LA PILA
    //COMO SE VAN A TRATAR OPERADORES Y OPERANDOS, SE USARÁ UN ARRAYLIST DE CARACETERES
    private ArrayList<Integer> pilaEntera;

    //CONSTRUCTOR
    public PilaEntera() {
        pilaEntera = new ArrayList<>();
    }

    //METODO PUSH (AGREGAR A LA PILA)
    public void push (int numero) {
        pilaEntera.add(numero);
    }

    //METODO POP (ELIMINAR EL ULTIMO ELEMENTO AGREGADO)
    public int pop () {
        return pilaEntera.remove(pilaEntera.size()-1);
    }

    //METODO PEEK (MOSTRAR ULTIMO ELEMENTO AGREGADO)
    public int peek () {
        return pilaEntera.get(pilaEntera.size()-1);
    }

    //METOOD PARA RETORNAR SI LA PILA ESTA VACIA
    public boolean isEmpty () {
        return pilaEntera.isEmpty();
    }

    //METODO PARA RETORNAR EL TAMAÑO DEL STACK
    public int size () {
        return pilaEntera.size();
    }
}
