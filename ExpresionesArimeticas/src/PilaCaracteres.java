import java.util.ArrayList;

//PILA DINAMICA DE CARACTERES
public class PilaCaracteres {

    //SE IMPLEMENTE UN ARRAYLIST PARA GENERAR UN COMPORTAMIENTO DINAMICO DE LA PILA
    //COMO SE VAN A TRATAR OPERADORES Y OPERANDOS, SE USARÁ UN ARRAYLIST DE CARATERES
    private ArrayList<Character> pilaCaracteres;

    //CONSTRUCTOR
    public PilaCaracteres() {
        pilaCaracteres = new ArrayList<>();
    }

    //METODO PUSH (AGREGAR A LA PILA)
    public void push (char token) {
        pilaCaracteres.add(token);
    }

    //METODO POP (ELIMINAR EL ULTIMO ELEMENTO AGREGADO)
    public char pop () {
        return pilaCaracteres.remove(pilaCaracteres.size()-1);
    }

    //METODO PEEK (MOSTRAR ULTIMO ELEMENTO AGREGADO)
    public char peek () {
        return pilaCaracteres.get(pilaCaracteres.size()-1);
    }

    //METOOD PARA RETORNAR SI LA PILA ESTA VACIA
    public boolean isEmpty () {
        return pilaCaracteres.isEmpty();
    }

    //METODO PARA RETORNAR EL TAMAÑO DEL STACK
    public int size () {
        return pilaCaracteres.size();
    }

}
