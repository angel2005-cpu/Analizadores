package analizador;

import java.util.ArrayList;

public class Sintactico {
    private ArrayList<Token> tokens;
    private int posicion;

    public Sintactico(ArrayList<Token> tokens) {
        this.tokens = tokens;
        this.posicion = 0;
    }

    public void analizarAsignacion() {
        check(Token.Tipos.TIPO_DATO, "Se esperaba un tipo de dato (int, double, etc.)");
        check(Token.Tipos.PALABRA, "Se esperaba un nombre de variable");
        check(Token.Tipos.OPERADOR, "Se esperaba un operador de asignación");
        check(Token.Tipos.NUMERO, "Se esperaba un valor numérico");
        check(Token.Tipos.FIN_SENTENCIA, "Falta el ; al final se la sentencia");

        if (posicion == tokens.size()) {
            System.out.println("¡Análisis sintáctico exitoso! La estructura es correcta.");
        } else {
            throw new RuntimeException("Error sintáctico: Elementos inesperados al final.");
        }
    }

    private void check(Token.Tipos tipoEsperado, String mensajeError) {
        if (posicion < tokens.size() && tokens.get(posicion).getTipo() == tipoEsperado) {
            posicion++;
        } else {
            String valorError = (posicion < tokens.size()) ? tokens.get(posicion).getValor() : "Fin de archivo";
            throw new RuntimeException("Error sintáctico en '" + valorError + "': " + mensajeError);
        }
    }
}