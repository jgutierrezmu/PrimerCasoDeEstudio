//CLASE QUE UTILIZA LA PILA DINAMICA PARA HACER LA TRANSFORMACION DE UNA EXPRESION INFIJA A POSTFIJA
public class TransformacionPostfija {

    //ATRIBUTOS
    private PilaCaracteres pilaCaracteres;
    private String expresionInfija;
    private String expresionPostfija;

    //CONSTRUCTOR
    public TransformacionPostfija (String expresionInfija) {
        this.expresionInfija = expresionInfija;
        this.pilaCaracteres = new PilaCaracteres();
        this.expresionPostfija = "";
    }

    //METODO QUE REALIZA LA CONVERSION DE UNA EXPRESION INFIJA A POSTFIJA
    public String hacerConversion () {
        for (int i=0; i<expresionInfija.length(); i++) {
            char elementoEvaluado = expresionInfija.charAt(i);
            switch (elementoEvaluado) {
                case '+', '-': //Para los operadores + y -
                    gotOper (elementoEvaluado,1); //Precendencia 1
                    break;
                case '*', '/': //Para los operadores * y /
                    gotOper (elementoEvaluado,2); //Precencia 2
                    break;
                case '(': //Parentesis que abre
                    pilaCaracteres.push(elementoEvaluado);
                    break;
                case ')': //Parentesis que cierra
                    gotParen (elementoEvaluado);
                    break;
                default: //Queda por defecto los operandos, se colocan de una vez en la salida
                    expresionPostfija = expresionPostfija + elementoEvaluado;
                    break;
            }
        }
        //AGREGAR LOS OPERADORES RESPECTIVOS
        while (!pilaCaracteres.isEmpty()) {
            expresionPostfija = expresionPostfija + pilaCaracteres.pop();
        }
        return expresionPostfija;
    }

    //METODO PARA COLOCAR EL OPERADOR RESPECTIVO
    public void gotOper (char opThis, int prec1) {
        while (!pilaCaracteres.isEmpty()) {
            char opTop = pilaCaracteres.pop();
            if (opTop == '(') {
                pilaCaracteres.push(opTop);
                break;
            } else {
                int prec2;
                if (opTop == '+' || opTop == '-') {
                    prec2 = 1;
                } else {
                    prec2 = 2;
                }
                if (prec2 < prec1) {
                    pilaCaracteres.push(opTop);
                    break;
                } else  {
                    expresionPostfija = expresionPostfija + opTop;
                }
            }
        }
        pilaCaracteres.push(opThis);
    }

    //METODO PARA COLOCAR EL PARENTESIS RESPECTIVO
    public void gotParen (char ch) {
        while (!pilaCaracteres.isEmpty()) {
            char chx =  pilaCaracteres.pop();
            if (chx == '(') {
                break;
            } else  {
                expresionPostfija = expresionPostfija + chx;
            }
        }
    }
}
