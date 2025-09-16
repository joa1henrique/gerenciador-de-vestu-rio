package itemDeRoupaIntima;

import interfacesDosItens.ILavavel;
import itensPrincipal.ItemAbstrato;
import lavagens.LavagemRepository;

public abstract class ItemDeRoupaIntima extends ItemAbstrato implements ILavavel {

    private int lavagens;
    private LavagemRepository lavagemRepo = new LavagemRepository();

    ItemDeRoupaIntima(String nome, String codigo, String cor, String loja, int tam, int estado) {
        super(nome, codigo, cor, loja, tam, estado);
        this.setParteDoCorpo(5);
        this.lavagens = 0;
    }

    @Override
    public void registrarLavagem(String codigo) {
        lavagemRepo.registrarLavagem(codigo);
        this.lavagens = lavagemRepo.contarLavagens(codigo);
    }

    public int getLavagens() {
        return lavagens;
    }

    public void setLavagens(int lavagens) {
        this.lavagens = lavagens;
    }
}
