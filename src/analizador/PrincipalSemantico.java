package analizador;

import java.util.ArrayList;

public class PrincipalSemantico {
    public static void main(String[] args) {
        String entrada = "int puntaje = 100;";

        try {
            // Léxico
            ArrayList<Token> tokens = Analizador.lex(entrada);
            System.out.println("1. Léxico: OK");

            // Sintáctico
            Sintactico parser = new Sintactico(tokens);
            parser.analizarAsignacion();
            System.out.println("2. Sintáctico: OK");

            // Semántico
            Semantico checker = new Semantico(tokens);
            checker.validar();
            System.out.println("3. Semántico: OK");

            System.out.println("\n>>> COMPILACIÓN TERMINADA CON ÉXITO");

        } catch (RuntimeException e) {
            System.err.println("\nFALLO DE COMPILACIÓN:");
            System.err.println(e.getMessage());
        }
    }
}