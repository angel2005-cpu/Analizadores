package analizador;

public class Token {
    private Tipos tipo;
    private String valor;

    public enum Tipos {
        TIPO_DATO("(int|double|String|float|boolean|char)"),
        PALABRA_RESERVADA("(if|while|else)"),
        NUMERO("[0-9]+"),
        OPERADOR("[*|/|+|-|=]"),
        PALABRA("[a-zA-ZáéíóúÁÉÍÓÚñÑ]+"),
        FIN_SENTENCIA(";"),
        LLAVE_IZQ("\\{"),
        LLAVE_DER("\\}"),
        PAR_IZQ("\\("),
        PAR_DER("\\)");

        public final String patron;

        Tipos(String s) {
            this.patron = s;
        }
    }

    public Tipos getTipo() {
        return tipo;
    }

    public void setTipo(Tipos tipo) {
        this.tipo = tipo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }
}