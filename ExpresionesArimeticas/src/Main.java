import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    //VARIABLES GLOBALES
    static int opcionUsuario = -1;
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    //METODO MAIN
    public static void main(String[] args) throws IOException {
        do {
            menu();
            opcionUsuario = Integer.parseInt(br.readLine());
            switch (opcionUsuario) {
                case 1:
                    convertirExpresion();
                    break;
                case 2:
                    evaluar();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    System.out.println("Creado por: Arturo G. (2025)");
                    break;
                default:
                     break;
            }
        } while (opcionUsuario != 0);
    }

    //MENU DEL SISTEMA
    public static void menu () {
        System.out.println("\n----Evaluación de expresiones aritméticas con pilas----");
        System.out.println("1. Hacer conversion infija a postfija");
        System.out.println("2. Evaluar expresión aritmética (tienen que ser numeros)");
        System.out.println("0. Salir del sistema");
        System.out.println("Digite la opcion que desea: ");
    }

    //METODO PARA CONVERTIR EXPRESION INFIJA A POSTFIJA
    public static void convertirExpresion () throws IOException {
        String expresionInfija;
        System.out.println("Digite la expresión que desea evaluar");
        System.out.println("- La expresión no puede contener espacios");
        System.out.println("- Únicamente se permiten: +,-,*,/,( y )");
        System.out.print("Expresion infija: ");
        expresionInfija = br.readLine();
        if (expresionInfija.isEmpty()) {
            System.out.println("Tiene que escribir algo");
        } else {
            TransformacionPostfija transformacion = new TransformacionPostfija(expresionInfija);
            System.out.println("Expresion postfija: " + transformacion.hacerConversion());
        }
    }

    //METODO PARA COVERTIR EXPRESION INFIJA A POSTIFIJA, PARA LUEGO HACER LA EVALUACION RESPECTIVA
    public static void evaluar() throws IOException {
        String expresionInfija;
        System.out.println("Digite la expresión que desea evaluar");
        System.out.println("- La expresión no puede contener espacios");
        System.out.println("- Únicamente se permiten: +,-,*,/,( y )");
        System.out.println("- Los operandos tienen que ser numeros, no se permiten variables simbolicas");
        System.out.println("- Solo se pueden colocar numeros enteros");
        System.out.print("Expresión infija: ");
        expresionInfija = br.readLine();
        if (expresionInfija.isEmpty()) {
            System.out.println("Tiene que escribir algo");
        } else {
            TransformacionPostfija transformacion = new TransformacionPostfija(expresionInfija);
            EvaluacionExpresion evualuacion = new EvaluacionExpresion(transformacion.hacerConversion());
            System.out.println("Resultado: " + evualuacion.evaluarExpresion());
        }
    }
}
