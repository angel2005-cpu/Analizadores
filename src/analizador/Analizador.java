package analizador;

import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Analizador {

    public static ArrayList<Token> lex(String entrada) {
        ArrayList<Token> tokens = new ArrayList<>();
        StringTokenizer st = new StringTokenizer(entrada, " \t\n\r\f=+-*/;(){}<>!", true);

        while (st.hasMoreTokens()) {
            String palabra = st.nextToken();

            if (palabra.trim().isEmpty())
                continue;

            boolean matched = false;

            for (Token.Tipos tipoEncontrado : Token.Tipos.values()) {
                Pattern p = Pattern.compile(tipoEncontrado.patron);
                Matcher m = p.matcher(palabra);

                if (m.matches()) {
                    Token t = new Token();
                    t.setTipo(tipoEncontrado);
                    t.setValor(palabra);
                    tokens.add(t);
                    matched = true;
                    break;
                }
            }

            if (!matched) {
                throw new RuntimeException("Token inválido: " + palabra);
            }
        }
        return tokens;
    }
}