package br.com.senai.rpg.model;

public class Personagem {
    private final String nome;
    private int vida = 100;
    private final int vidaMaxima = 100;
    private int ataque = 18;
    private int defesa = 5;
    private int experiencia = 0;
    private int nivel = 1;
    private int moedas = 0;

    public Personagem(String nome) {
        this.nome = nome;
    }

    public void receberDano(int dano) {
        if (defendendo) {
            vida = Math.max(0, vida - Math.max(0, dano - defesa));
            defendendo = false;
        } else {
            vida = Math.max(0, vida - Math.max(0, dano));
        }
    }

    public void curar(int quantidade) {
        vida = Math.min(vidaMaxima, vida + Math.max(0, quantidade));
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    private boolean defendendo = false;

    public int defender() {
        this.defendendo = true;
        return defesa;
    }

    private int XpParaProximoNivel() {
        return 100 * nivel;
    }

    // Pontos de extensão para os desafios
    public void adicionarExperiencia(int quantidade) {
        experiencia += Math.max(0, quantidade);

        if (quantidade > 0) {
            experiencia += quantidade;
        }
            verificarNivel();
    }

    private void verificarNivel() {
        while (experiencia >= XpParaProximoNivel()) {
            experiencia -= XpParaProximoNivel();
            subirNivel();
        }
    }
    public void subirNivel() {
        nivel++;
        ataque += 3;
        defesa += 1;
        vida = vidaMaxima;
    }
    public void adicionarMoedas(int quantidade) { moedas += Math.max(0, quantidade); }
    public boolean gastarMoedas(int quantidade) {
        if (quantidade < 0 || moedas < quantidade) return false;
        moedas -= quantidade;
        return true;
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getAtaque() { return ataque; }
    public int getDefesa() { return defesa; }
    public int getExperiencia() { return experiencia; }
    public int getNivel() { return nivel; }
    public int getMoedas() { return moedas; }
}
