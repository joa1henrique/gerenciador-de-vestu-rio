package enums;

public enum EnumParteDoCorpo {
    CABECA(1),
    TRONCO(2),
    PERNAS(3),
    CALCADO(4),
    ROUPA_INTIMA(5),
    COBERTURA(6),
    ACESSORIO(7);

    private final int codigo;

    EnumParteDoCorpo(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public static EnumParteDoCorpo fromCodigo(int codigo) {
        for (EnumParteDoCorpo parte : values()) {
            if (parte.codigo == codigo) {
                return parte;
            }
        }
        throw new IllegalArgumentException("Código inválido: " + codigo);
    }
}
