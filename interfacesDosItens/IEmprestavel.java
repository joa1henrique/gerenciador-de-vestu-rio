package interfacesDosItens;

public interface IEmprestavel {	
	public void registrarEmprestimo(String codigo);
		
	public long quantidadeDeDiasDesdeOEmprestimo(String codigo);
	
	public void registrarDevolucao(String codigo);
}
