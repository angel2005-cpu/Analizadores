package analizador;

import java.util.ArrayList;

public class PrincipalSintactico {
    public static void main(String[] args) {
        String entrada = "int puntaje = 10;";

        try {
            // Análisis Léxico
            ArrayList<Token> tokens = Analizador.lex(entrada);

            // Análisis Sintáctico
            Sintactico parser = new Sintactico(tokens);
            parser.analizarAsignacion();

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
        }
    }
}