package br.com.senai.rpg.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {
    private final List<Item> itens = new ArrayList<>();
    private int pocoes = 1;

    public int getQuantidadePocoes() { return pocoes; }
    public List<Item> getItens() { return Collections.unmodifiableList(itens); }
    public void adicionarPocao() { pocoes++; }
    public boolean consumirPocao() {
        if (pocoes <= 0) return false;
        pocoes--;
        return true;
    }
    public void adicionarItem(Item item) { if (item != null) itens.add(item); }
}
