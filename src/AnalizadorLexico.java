import java.util.*;
import java.util.regex.*;

public class AnalizadorLexico {

    // Definición de tokens
    public enum TokenType {
        // Palabras reservadas
        IF("if"),
        ELSE("else"),
        WHILE("while"),
        FOR("for"),
        INT("int"),
        FLOAT("float"),
        STRING("string"),

        // Operadores
        SUMA("\\+"),
        RESTA("-"),
        MULTIPLICACION("\\*"),
        DIVISION("/"),
        ASIGNACION("="),
        IGUALDAD("=="),
        DIFERENTE("!="),
        MENOR("<"),
        MAYOR(">"),

        // Símbolos
        PARENTESIS_ABRE("\\("),
        PARENTESIS_CIERRA("\\)"),
        LLAVE_ABRE("\\{"),
        LLAVE_CIERRA("\\}"),
        PUNTO_COMA(";"),
        COMA(","),

        // Literales
        NUMERO_ENTERO("\\d+"),
        NUMERO_DECIMAL("\\d+\\.\\d+"),
        IDENTIFICADOR("[a-zA-Z_][a-zA-Z0-9_]*"),
        CADENA("\"[^\"]*\""),

        // Comentarios
        COMENTARIO_LINEA("//.*"),
        COMENTARIO_BLOQUE("/\\*.*?\\*/", Pattern.DOTALL),

        // Espacios (ignorar)
        ESPACIO("\\s+"),

        // Token desconocido
        DESCONOCIDO(".+");

        private final String patron;
        private final Pattern pattern;

        TokenType(String patron) {
            this.patron = patron;
            this.pattern = Pattern.compile("^" + patron);
        }

        TokenType(String patron, int flags) {
            this.patron = patron;
            this.pattern = Pattern.compile("^" + patron, flags);
        }

        public Pattern getPattern() {
            return pattern;
        }
    }

    // Clase para representar un token
    public static class Token {
        private TokenType tipo;
        private String valor;
        private int linea;
        private int columna;

        public Token(TokenType tipo, String valor, int linea, int columna) {
            this.tipo = tipo;
            this.valor = valor;
            this.linea = linea;
            this.columna = columna;
        }

        public TokenType getTipo() {
            return tipo;
        }

        public String getValor() {
            return valor;
        }

        public int getLinea() {
            return linea;
        }

        public int getColumna() {
            return columna;
        }

        @Override
        public String toString() {
            return String.format("Token[tipo=%s, valor='%s', linea=%d, columna=%d]",
                    tipo, valor, linea, columna);
        }
    }

    // El analizador léxico principal
    public static class Lexer {
        private String entrada;
        private int posicion;
        private int linea;
        private int columna;
        private List<Token> tokens;
        private List<String> errores;

        public Lexer() {
            this.tokens = new ArrayList<>();
            this.errores = new ArrayList<>();
        }

        public void analizar(String entrada) {
            this.entrada = entrada;
            this.posicion = 0;
            this.linea = 1;
            this.columna = 1;
            this.tokens.clear();
            this.errores.clear();

            while (posicion < entrada.length()) {
                String subEntrada = entrada.substring(posicion);
                boolean encontrado = false;

                // Probar cada tipo de token
                for (TokenType tipo : TokenType.values()) {
                    Matcher matcher = tipo.getPattern().matcher(subEntrada);

                    if (matcher.find()) {
                        String tokenValor = matcher.group();

                        // Ignorar espacios y comentarios
                        if (tipo != TokenType.ESPACIO &&
                                tipo != TokenType.COMENTARIO_LINEA &&
                                tipo != TokenType.COMENTARIO_BLOQUE) {

                            Token token = new Token(tipo, tokenValor, linea, columna);
                            tokens.add(token);
                        }

                        // Actualizar posición, línea y columna
                        posicion += tokenValor.length();
                        actualizarPosicion(tokenValor);
                        encontrado = true;
                        break;
                    }
                }

                if (!encontrado) {
                    // Caracter no reconocido
                    String error = String.format("Caracter no reconocido '%c' en línea %d, columna %d",
                            entrada.charAt(posicion), linea, columna);
                    errores.add(error);
                    posicion++;
                    columna++;
                }
            }
        }

        private void actualizarPosicion(String token) {
            for (char c : token.toCharArray()) {
                if (c == '\n') {
                    linea++;
                    columna = 1;
                } else {
                    columna++;
                }
            }
        }

        public List<Token> getTokens() {
            return tokens;
        }

        public List<String> getErrores() {
            return errores;
        }

        public void imprimirResultados() {
            System.out.println("\n=== RESULTADOS DEL ANÁLISIS LÉXICO ===");
            System.out.println("Tokens encontrados (" + tokens.size() + "):");
            System.out.println("----------------------------------------");

            for (Token token : tokens) {
                System.out.println(token);
            }

            if (!errores.isEmpty()) {
                System.out.println("\nERRORES (" + errores.size() + "):");
                System.out.println("----------------------------------------");
                for (String error : errores) {
                    System.out.println("❌ " + error);
                }
            }
        }
    }

    // Clase principal con menú interactivo
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Lexer lexer = new Lexer();

        while (true) {
            mostrarMenu();
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    analizarDesdeConsola(scanner, lexer);
                    break;
                case "2":
                    analizarEjemplo(lexer);
                    break;
                case "3":
                    System.out.println("¡Hasta luego!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== ANALIZADOR LÉXICO ===");
        System.out.println("1. Ingresar código para analizar");
        System.out.println("2. Analizar código de ejemplo");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void analizarDesdeConsola(Scanner scanner, Lexer lexer) {
        System.out.println("\nIngrese el código a analizar (línea vacía para terminar):");
        StringBuilder codigo = new StringBuilder();

        while (true) {
            String linea = scanner.nextLine();
            if (linea.isEmpty()) {
                break;
            }
            codigo.append(linea).append("\n");
        }

        if (codigo.length() > 0) {
            lexer.analizar(codigo.toString());
            lexer.imprimirResultados();
        } else {
            System.out.println("No se ingresó código para analizar.");
        }
    }

    private static void analizarEjemplo(Lexer lexer) {
        String ejemplo = "int main() {\n" +
                "    int x = 10;\n" +
                "    float y = 3.14;\n" +
                "    string mensaje = \"Hola mundo\";\n" +
                "    \n" +
                "    if (x > 5) {\n" +
                "        // Esto es un comentario\n" +
                "        x = x * 2;\n" +
                "    }\n" +
                "    \n" +
                "    /* Comentario\n" +
                "       de varias líneas */\n" +
                "    while (x < 100) {\n" +
                "        x = x + 10;\n" +
                "    }\n" +
                "    \n" +
                "    return 0;\n" +
                "}";

        System.out.println("\n=== CÓDIGO DE EJEMPLO ===");
        System.out.println(ejemplo);

        lexer.analizar(ejemplo);
        lexer.imprimirResultados();
    }
}