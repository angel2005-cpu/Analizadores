package analizador;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        String entrada = "int num = 10;";

        try {
            ArrayList<Token> resultado = Analizador.lex(entrada);

            for (Token t : resultado) {
                System.out.println(t.getTipo() + ": " + t.getValor());
            }
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
        }
    }
}