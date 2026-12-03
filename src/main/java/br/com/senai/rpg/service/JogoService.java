package br.com.senai.rpg.service;

import br.com.senai.rpg.model.EstadoJogo;
import br.com.senai.rpg.model.Personagem;
import java.util.Random;

public class JogoService {
    private final Random random = new Random();

    // Ponto único de entrada usado pela JSP. Não renomear sem alterar jogo.jsp.
    public void executarAcao(EstadoJogo jogo, String acao) {
        if (jogo == null || acao == null) return;
        switch (acao) {
            case "atacar" -> atacar(jogo);
            case "defender" -> defender(jogo);
            case "fugir" -> fugir(jogo);
            case "usarPocao" -> usarPocao(jogo);
            case "usarHabilidade" -> habilidadeAindaNaoImplementada(jogo);
            case "comprarPocao" -> comprarPocao(jogo);
            default -> jogo.setMensagemInterface("Ação desconhecida.");
        }
    }

    public void atacar(EstadoJogo jogo) {
        if (!podeJogar(jogo)) return;
        int dano = jogo.getPersonagem().getAtaque();
        jogo.getMonstro().receberDano(dano);
        jogo.adicionarHistorico(jogo.getPersonagem().getNome() + " causou " + dano + " de dano ao Goblin.");
        if (!jogo.getMonstro().estaVivo()) {
            jogo.encerrar("vitória");
            jogo.adicionarHistorico("Você venceu! O Goblin foi derrotado.");
            //desafio, dar experiencia ao matar
            jogo.getPersonagem().adicionarExperiencia(jogo.getMonstro().getExperienciaRecompensa());
            return;

        }
        turnoDoMonstro(jogo, false);
    }

    public void defender(EstadoJogo jogo) {
        if (!podeJogar(jogo)) return;
        jogo.adicionarHistorico(jogo.getPersonagem().getNome() + " assumiu uma posição defensiva.");
        turnoDoMonstro(jogo, true);
    }

    public void fugir(EstadoJogo jogo) {
        if (!podeJogar(jogo)) return;
        if (random.nextInt(100) < 50) {
            jogo.encerrar("fuga");
            jogo.adicionarHistorico("Você conseguiu fugir da batalha.");
        } else {
            jogo.adicionarHistorico("A tentativa de fuga falhou!");
            turnoDoMonstro(jogo, false);
        }
    }

    // DESAFIO: implementar consumo de poção, incluindo recuperação de vida.
    private void usarPocao(EstadoJogo jogo) {
        if (!podeJogar(jogo)) return;
        if(jogo.getInventario().consumirPocao()) {
            jogo.getPersonagem().curar(30);
            jogo.adicionarHistorico("Você usou uma poção e recuperou 30 de vida.");
        } else {
            jogo.adicionarHistorico("Você não tem poções para usar!");
        }

    }

    // DESAFIO: implementar habilidade conforme a classe do personagem.
    private void habilidadeAindaNaoImplementada(EstadoJogo jogo) {
        jogo.setMensagemInterface("Habilidades ainda não foram implementadas.");
    }

    // DESAFIO: implementar compra, validar saldo e adicionar poção ao inventário.
    private void comprarPocao(EstadoJogo jogo) {
        if (jogo.getPersonagem().gastarMoedas(10)) {
            jogo.getInventario().adicionarPocao();
            jogo.adicionarHistorico("Você comprou uma poção por 10 moedas.");
        } else {
            jogo.adicionarHistorico("Você não tem moedas suficientes para comprar uma poção.");
        }

    }

    private void turnoDoMonstro(EstadoJogo jogo, boolean defendendo) {
        Personagem p = jogo.getPersonagem();
        int dano = jogo.getMonstro().getAtaque();
        if (defendendo) dano = Math.max(1, dano / 2);
        dano = Math.max(0, dano - p.getDefesa());
        p.receberDano(dano*2);
        jogo.adicionarHistorico("Goblin causou " + dano + " de dano em " + p.getNome() + ".");

    }

    private boolean podeJogar(EstadoJogo jogo) {
        return jogo != null && !jogo.isBatalhaEncerrada();
    }
}
