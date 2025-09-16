package itemDoTronco;

import interfacesDosItens.IEmprestavel;
import interfacesDosItens.ILavavel;
import itensPrincipal.ItemAbstrato;
import emprestimos.EmprestimoRepository;
import lavagens.LavagemRepository;

public abstract class ItemDoTronco extends ItemAbstrato implements IEmprestavel, ILavavel {
    private boolean isEmprestado = false;
    private long dataDeEmprestimo;
    private int lavagens;
    private EmprestimoRepository emprestimoRepo = new EmprestimoRepository();
    private LavagemRepository lavagemRepo = new LavagemRepository();

    ItemDoTronco(String nome, String codigo, String cor, String loja, int tam, int estado) {
        super(nome, codigo, cor, loja, tam, estado);
        this.setParteDoCorpo(2);
        this.lavagens = 0;
    }

    @Override
    public void registrarEmprestimo(String codigo) {
        emprestimoRepo.registrarEmprestimo(codigo);
        this.setEmprestado(true);
        this.setDataDeEmprestimo(0); // a data real é controlada pelo repositório
    }

    @Override
    public long quantidadeDeDiasDesdeOEmprestimo(String codigo) {
        int dias = emprestimoRepo.quantidadeDeDiasDesdeEmprestimo(codigo);
        return dias >= 0 ? dias : 0;
    }

    @Override
    public void registrarDevolucao(String codigo) {
        emprestimoRepo.registrarDevolucao(codigo);
        this.setEmprestado(false);
        this.setDataDeEmprestimo(0);
    }

    @Override
    public void registrarLavagem(String codigo) {
        lavagemRepo.registrarLavagem(codigo);
        this.lavagens = lavagemRepo.contarLavagens(codigo);
    }

    public boolean isEmprestado() {
        return isEmprestado;
    }

    public void setEmprestado(boolean isEmprestado) {
        this.isEmprestado = isEmprestado;
    }

    public long getDataDeEmprestimo() {
        return dataDeEmprestimo;
    }

    public void setDataDeEmprestimo(long dataDeEmprestimo) {
        this.dataDeEmprestimo = dataDeEmprestimo;
    }

    public int getLavagens() {
        return lavagens;
    }

    public void setLavagens(int lavagens) {
        this.lavagens = lavagens;
    }
}
