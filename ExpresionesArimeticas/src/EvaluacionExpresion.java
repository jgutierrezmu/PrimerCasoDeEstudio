//CLASE QUE IMPLEMENTE LA PILA DE OPERANDOS PARA REALIZAR LA EVALUACION DE UNA EXPRESION POSTIFIJA
public class EvaluacionExpresion {

    //ATRIBUTOS
    private PilaEntera pila;
    private String expresionPostfija;

    //CONSTRUCTOR
    public EvaluacionExpresion(String expresionPostfija) {
        this.expresionPostfija = expresionPostfija;
        this.pila = new PilaEntera();
    }

    //METODO PARA EVALUAR UNA EXPRESION INFIJA
    public double evaluarExpresion() {
        char elemento;
        int numUno, numDos, resultado = 0;

        for (int i = 0; i < this.expresionPostfija.length(); i++) {
            elemento = this.expresionPostfija.charAt(i);

            if (elemento == ' ') continue; //EVITAR ESPACIOS VACIOS

            //SIEMPRE Y CUANDO SEA INTEGER, LO AGREGA AL STACK
            if (elemento >= '0' && elemento <= '9') {
                pila.push((int) (elemento - '0'));
            } else {
                //REVISAR LA VALIDEZ DEL TAMAÑO DE LA EXPRESION POSTFIJA
                if (pila.size() < 2) {
                    throw new IllegalArgumentException("Expresión postfija inválida.");
                }

                //OPERANDOS RESPECTIVOS PARA REALZIAR EVALUACION
                numUno = pila.pop();
                numDos = pila.pop();

                switch (elemento) {
                    case '+': //CASO DONDE SEA SUMA
                        resultado = numDos + numUno;
                        break;
                    case '-': //CASO DONDE SEA RESTA
                        resultado = numDos - numUno;
                        break;
                    case '*': //CASO DONDE SEA MULTIPLICACION
                        resultado = numDos * numUno;
                        break;
                    case '/': //CASO DONDE SEA DIVISION
                        if (numUno == 0) throw new ArithmeticException("División por cero"); //NO SE PUEDEN DIVIDIR NUMEROS ENTRE CERO
                        resultado = numDos / numUno;
                        break;
                    default:
                        throw new IllegalArgumentException("Operador inválido: " + elemento);
                }
                pila.push(resultado);
            }
        }
        if (pila.size() != 1) {
            throw new IllegalArgumentException("Expresión postfija mal formada.");
        }
        return pila.pop();
    }
}

