package br.com.senai.rpg.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class EstadoJogo implements Serializable {
    private final Personagem personagem;
    private final Monstro monstro;
    private final Inventario inventario = new Inventario();
    private final List<String> historico = new ArrayList<>();
    private boolean batalhaEncerrada;
    private String resultado = "";
    private String mensagemInterface = "Escolha sua próxima ação.";


    public EstadoJogo(String nome) {
        this(nome, ClassePersonagem.GUERREIRO);
    }

    public EstadoJogo(String nome, ClassePersonagem classe) {
        personagem = new Personagem(nome, classe);
        monstro = new Monstro("Goblin", 65, 12, 30);
        adicionarHistorico("A aventura começou (" + classe + "). Um Goblin apareceu!");
    }

    public Personagem getPersonagem() { return personagem; }
    public Monstro getMonstro() { return monstro; }
    public Inventario getInventario() { return inventario; }
    public List<String> getHistorico() { return historico; }
    public boolean isBatalhaEncerrada() { return batalhaEncerrada; }
    public String getResultado() { return resultado; }
    public String getMensagemInterface() { return mensagemInterface; }
    public void setMensagemInterface(String mensagem) { mensagemInterface = mensagem; }

    public void adicionarHistorico(String mensagem) {
        historico.add(0, mensagem);
        if (historico.size() > 8) historico.remove(historico.size() - 1);
    }
    public void encerrar(String resultado) { batalhaEncerrada = true; this.resultado = resultado; }
}
