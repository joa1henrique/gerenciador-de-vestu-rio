package itemDeAcessorio;

import interfacesDosItens.IEmprestavel;
import itensPrincipal.ItemAbstrato;
import emprestimos.EmprestimoRepository;

public abstract class ItemDeAcessorio extends ItemAbstrato implements IEmprestavel {

    private boolean isEmprestado = false;
    private long dataDeEmprestimo;
    private EmprestimoRepository emprestimoRepo = new EmprestimoRepository();

    ItemDeAcessorio(String nome, String codigo, String cor, String loja, int tam, int estado) {
        super(nome, codigo, cor, loja, tam, estado);
        this.setParteDoCorpo(7);
    }

    @Override
    public void registrarEmprestimo(String codigo) {
        emprestimoRepo.registrarEmprestimo(codigo);
        this.setEmprestado(true);
        this.setDataDeEmprestimo(0); // Pode deixar 0, o repositório guarda a data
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
}
