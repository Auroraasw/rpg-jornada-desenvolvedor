package br.com.senai.rpg.model;

public class Monstro {
    private final String nome;
    private int vida;
    private final int vidaMaxima;
    private final int ataque;
    private final int experienciaRecompensa;

    public Monstro(String nome, int vida, int ataque, int experienciaRecompensa) {
        this.nome = nome;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.ataque = ataque;
        this.experienciaRecompensa = experienciaRecompensa;
    }

    public void receberDano(int dano) { vida = Math.max(0, vida - Math.max(0, dano)); }
    public boolean estaVivo() { return vida > 0; }
    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getAtaque() { return ataque; }
    public int getExperienciaRecompensa() { return experienciaRecompensa; }
}
