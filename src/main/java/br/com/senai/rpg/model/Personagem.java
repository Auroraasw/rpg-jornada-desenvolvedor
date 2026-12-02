package br.com.senai.rpg.model;

public class Personagem {
    private final String nome;
    private int vida;
    private final int vidaMaxima;
    private int ataque;
    private int defesa;
    private int experiencia = 0;
    private int nivel = 1;
    private int moedas = 0;

    public Personagem(String nome, ClassePersonagem classe) {
        this.nome = nome;
        switch (classe){
            case AVENTUREIRO:
                this.vida = 100;
                this.vidaMaxima = 100;
                this.ataque = 10;
                this.defesa = 5;
                break;
            case GUERREIRO:
                this.vida = 120;
                this.vidaMaxima = 120;
                this.ataque = 12;
                this.defesa = 8;
                break;
            case MAGO:
                this.vida = 80;
                this.vidaMaxima = 80;
                this.ataque = 15;
                this.defesa = 3;
                break;
            case ARQUEIRO:
                this.vida = 90;
                this.vidaMaxima = 90;
                this.ataque = 14;
                this.defesa = 4;
                break;
            default:
                throw new IllegalArgumentException("Classe de personagem não suportada");
        }

    }

    public void receberDano(int dano) { vida = Math.max(0, vida - Math.max(0, dano)); }
    public void curar(int quantidade) { vida = Math.min(vidaMaxima, vida + Math.max(0, quantidade)); }
    public boolean estaVivo() { return vida > 0; }

    // Pontos de extensão para os desafios
    public void adicionarExperiencia(int quantidade) {
        if (quantidade > 0) {
            experiencia += quantidade;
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
