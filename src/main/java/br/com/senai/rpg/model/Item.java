package br.com.senai.rpg.model;

public class Item {
    private final String nome;
    private final String descricao;
    private final int quantidadeCura;
    private final int preco;

    public Item(String nome, String descricao, int quantidadeCura, int preco) {
        this.nome = nome; this.descricao = descricao;
        this.quantidadeCura = quantidadeCura; this.preco = preco;
    }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public int getQuantidadeCura() { return quantidadeCura; }
    public int getPreco() { return preco; }
}
