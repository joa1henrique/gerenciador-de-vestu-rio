package itensPrincipal;

import enums.EnumEstadoDeConservacao;
import enums.EnumParteDoCorpo;
import enums.EnumTamanho;

public abstract class ItemAbstrato {
	private String nomeItem;
	private String codigoItem;
	private String cor;
	private String lojaDeOrigem;
	private EnumParteDoCorpo parteDoCorpo;
	private EnumTamanho tamanho;
	private EnumEstadoDeConservacao estadoDeConservacao;
	private int usos;
	
	protected ItemAbstrato(String nome, String codigo, String cor, String loja, int tam, int estado) {
		this.nomeItem = nome;
		this.codigoItem = codigo;
		this.cor = cor;
		this.lojaDeOrigem = loja;
		this.tamanho = EnumTamanho.fromCodigo(tam);
		this.estadoDeConservacao = EnumEstadoDeConservacao.fromCodigo(estado);
		this.usos = 0;
	}
	
	public void registrarUso() {
		this.setUsos(this.usos+1);
	}
	
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	
	public EnumTamanho getTamanho() {
		return tamanho;
	}
	public void setTamanho(int tamanho) {
		this.tamanho = EnumTamanho.fromCodigo(tamanho);
	}
	public String getLojaDeOrigem() {
		return lojaDeOrigem;
	}
	public void setLojaDeOrigem(String lojaDeOrigem) {
		this.lojaDeOrigem = lojaDeOrigem;
	}
	public EnumEstadoDeConservacao getEstadoDeConservacao() {
		return estadoDeConservacao;
	}
	public void setEstadoDeConservacao(int estado) {
		this.estadoDeConservacao = EnumEstadoDeConservacao.fromCodigo(estado);
	}
	public int getUsos() {
		return usos;
	}
	public void setUsos(int usos) {
		this.usos = usos;
	}
	public String getNomeItem() {
		return nomeItem;
	}
	public void setNomeItem(String nome) {
		this.nomeItem = nome;
	}

	public String getCodigoItem() {
		return codigoItem;
	}

	public void setCodigoItem(String codigoItem) {
		this.codigoItem = codigoItem;
	}

	public EnumParteDoCorpo getParteDoCorpo() {
		return parteDoCorpo;
	}
	
	public void setParteDoCorpo(int codigo) {
		this.parteDoCorpo=EnumParteDoCorpo.fromCodigo(codigo);
	}
	
	
}
