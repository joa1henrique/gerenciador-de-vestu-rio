package itemDeCobertura;

import interfacesDosItens.IEmprestavel;
import interfacesDosItens.ILavavel;
import itensPrincipal.ItemAbstrato;
import emprestimos.EmprestimoRepository;
import lavagens.LavagemRepository;

public abstract class ItemDeCobertura extends ItemAbstrato implements IEmprestavel, ILavavel {

    private boolean isEmprestado = false;
    private long dataDeEmprestimo;
    private int lavagens;
    private EmprestimoRepository emprestimoRepo = new EmprestimoRepository();
    private LavagemRepository lavagemRepo = new LavagemRepository();

    ItemDeCobertura(String nome, String codigo, String cor, String loja, int tam, int estado) {
        super(nome, codigo, cor, loja, tam, estado);
        this.setParteDoCorpo(6);
        this.lavagens = 0;
    }

    @Override
    public void registrarEmprestimo(String codigo) {
        emprestimoRepo.registrarEmprestimo(codigo);
        this.isEmprestado = true;
        this.dataDeEmprestimo = System.currentTimeMillis();
    }

    @Override
    public long quantidadeDeDiasDesdeOEmprestimo(String codigo) {
        return emprestimoRepo.quantidadeDeDiasDesdeEmprestimo(codigo);
    }

    @Override
    public void registrarDevolucao(String codigo) {
        emprestimoRepo.registrarDevolucao(codigo);
        this.isEmprestado = false;
        this.dataDeEmprestimo = 0;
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
