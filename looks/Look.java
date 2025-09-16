package looks;

import java.util.ArrayList;
import java.util.List;
import itemCalcado.*;
import itemDaCabeca.*;
import itemDasPernas.*;
import itemDeAcessorio.*;
import itemDeCobertura.*;
import itemDeRoupaIntima.*;
import itemDoTronco.*;

import itensPrincipal.ItemAbstrato;
import itensPrincipal.RepositorioItemTxt;

public class Look {
    private String codigoLook;
    private int temItemDeCabeca = 0;
    private int temItemDeTronco = 0;
    private int temItemDePernas = 0;
    private int temItemDeCalcado = 0;
    private int temItemDeRoupaIntima = 0;
    private int temItemDeCobertura = 0;
    private List<ItemAbstrato> conjuntoDeItens;
    private int usos = 0;

    public Look(String codigo, List<ItemAbstrato> lista) {
    	this.codigoLook = codigo;
        this.conjuntoDeItens = new ArrayList<>(lista);
    }
    
    public Look(String codigo) {
    	this.codigoLook = codigo;
    	this.conjuntoDeItens = new ArrayList<>();
    }

    public void adicionarItem(ItemAbstrato item) {
        if (item instanceof ItemDaCabeca) {
            if (temItemDeCabeca == 1)
                throw new IllegalStateException("Já existe um item de cabeça neste look.");
            temItemDeCabeca = 1;
        } else if (item instanceof ItemDoTronco) {
            if (temItemDeTronco == 1)
                throw new IllegalStateException("Já existe um item do tronco neste look.");
            temItemDeTronco = 1;
        } else if (item instanceof ItemDasPernas) {
            if (temItemDePernas == 1)
                throw new IllegalStateException("Já existe um item das pernas neste look.");
            temItemDePernas = 1;
        } else if (item instanceof ItemCalcado) {
            if (temItemDeCalcado == 1)
                throw new IllegalStateException("Já existe um calçado neste look.");
            temItemDeCalcado = 1;
        } else if (item instanceof ItemDeRoupaIntima) {
            if (temItemDeRoupaIntima == 1)
                throw new IllegalStateException("Já existe uma roupa íntima neste look.");
            temItemDeRoupaIntima = 1;
        } else if (item instanceof ItemDeCobertura) {
            if (temItemDeCobertura == 1)
                throw new IllegalStateException("Já existe um item de cobertura neste look.");
            temItemDeCobertura = 1;
        } else if (item instanceof ItemDeAcessorio) {
        } else {
            throw new IllegalArgumentException("Tipo de item desconhecido: " + item.getClass().getSimpleName());
        }

        conjuntoDeItens.add(item);
    }
    
    public void adicionarItem(String codigo) {
        RepositorioItemTxt repo = new RepositorioItemTxt();
        ItemAbstrato item = repo.buscarPorCodigo(codigo);
        if (item == null) {
            throw new IllegalArgumentException("Item com código " + codigo + " não encontrado.");
        }
        adicionarItem(item);
    }

    public String formatarItensDoLook() {
        StringBuilder sb = new StringBuilder();
        for (ItemAbstrato item : conjuntoDeItens) {
            sb.append(item.getNomeItem()).append(", ");
        }
        if (sb.length() >= 2) {
            sb.setLength(sb.length() - 2);
        }
        return sb.toString();
    }

    public String getCodigoLook() { return codigoLook; }
    public void setCodigoLook(String codigoLook) { this.codigoLook = codigoLook; }
    public int getTemItemDeCabeca() { return temItemDeCabeca; }
    public void setTemItemDeCabeca(int temItemDeCabeca) { this.temItemDeCabeca = temItemDeCabeca; }
    public int getTemItemDeTronco() { return temItemDeTronco; }
    public void setTemItemDeTronco(int temItemDeTronco) { this.temItemDeTronco = temItemDeTronco; }
    public int getTemItemDePernas() { return temItemDePernas; }
    public void setTemItemDePernas(int temItemDePernas) { this.temItemDePernas = temItemDePernas; }
    public int getTemItemDeCalcado() { return temItemDeCalcado; }
    public void setTemItemDeCalcado(int temItemDeCalcado) { this.temItemDeCalcado = temItemDeCalcado; }
    public int getTemItemDeRoupaIntima() { return temItemDeRoupaIntima; }
    public void setTemItemDeRoupaIntima(int temItemDeRoupaIntima) { this.temItemDeRoupaIntima = temItemDeRoupaIntima; }
    public int getTemItemDeCobertura() { return temItemDeCobertura; }
    public void setTemItemDeCobertura(int temItemDeCobertura) { this.temItemDeCobertura = temItemDeCobertura; }
    public List<ItemAbstrato> getConjuntoDeItens() { return conjuntoDeItens; }
    public void setConjuntoDeItens(List<ItemAbstrato> conjuntoDeItens) { this.conjuntoDeItens = conjuntoDeItens; }
    public int getUsos() { return usos; }
    public void setUsos(int usos) { this.usos = usos; }
}
