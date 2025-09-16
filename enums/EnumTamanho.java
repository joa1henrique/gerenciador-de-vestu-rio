package enums;

public enum EnumTamanho {
    P(1),
    M(2),
    G(3),
    GG(4);

    private final int codigo;

    EnumTamanho(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public static EnumTamanho fromCodigo(int codigo) {
        for (EnumTamanho tamanho : values()) {
            if (tamanho.codigo == codigo) {
                return tamanho;
            }
        }
        throw new IllegalArgumentException("Código inválido: " + codigo);
    }
}
