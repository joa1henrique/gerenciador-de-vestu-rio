package enums;

public enum EnumEstadoDeConservacao {
    NOVO(1),
    SEMINOVO(2),
    USADO(3);

    private final int codigo;

    EnumEstadoDeConservacao(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public static EnumEstadoDeConservacao fromCodigo(int codigo) {
        for (EnumEstadoDeConservacao estado : values()) {
            if (estado.codigo == codigo) {
                return estado;
            }
        }
        throw new IllegalArgumentException("Código inválido: " + codigo);
    }
}
