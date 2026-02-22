package analizador;

import java.util.HashMap;
import java.util.ArrayList;

public class Semantico {
    private ArrayList<Token> tokens;
    // Tabla de símbolos: Nombre de la variable -> Tipo de dato
    private HashMap<String, String> tablaSimbolos;

    public Semantico(ArrayList<Token> tokens) {
        this.tokens = tokens;
        this.tablaSimbolos = new HashMap<>();
    }

    public void validar() {
        // TIPO_DATO (index 0), PALABRA (index 1), OPERADOR (index 2), NUMERO (index 3)
        String tipoDato = tokens.get(0).getValor();
        String nombreVar = tokens.get(1).getValor();
        String valorAsignado = tokens.get(3).getValor();

        if (tablaSimbolos.containsKey(nombreVar)) {
            throw new RuntimeException("Error Semántico: La variable '" + nombreVar + "' ya ha sido declarada.");
        }

        if (tipoDato.equals("int")) {
            if (!esEntero(valorAsignado)) {
                throw new RuntimeException("Error Semántico: No se puede asignar '" + valorAsignado + "' a una variable tipo int.");
            }
        }

        tablaSimbolos.put(nombreVar, tipoDato);
        System.out.println("¡Análisis semántico exitoso! Variable '" + nombreVar + "' registrada como " + tipoDato + ".");
    }

    private boolean esEntero(String cadena) {
        try {
            Integer.parseInt(cadena);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}