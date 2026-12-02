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
            // DESAFIO: conceder XP e moedas ao vencer.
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
        jogo.setMensagemInterface("O uso de poções ainda precisa ser implementado.");
        jogo.adicionarHistorico("Você tentou usar uma poção, mas essa mecânica ainda não está pronta.");
    }

    // DESAFIO: implementar habilidade conforme a classe do personagem.
    private void habilidadeAindaNaoImplementada(EstadoJogo jogo) {
        jogo.setMensagemInterface("Habilidades ainda não foram implementadas.");
    }

    // DESAFIO: implementar compra, validar saldo e adicionar poção ao inventário.
    private void comprarPocao(EstadoJogo jogo) {
        jogo.setMensagemInterface("A loja ainda precisa ser implementada.");
    }

    private void turnoDoMonstro(EstadoJogo jogo, boolean defendendo) {
        Personagem p = jogo.getPersonagem();
        int dano = jogo.getMonstro().getAtaque();
        if (defendendo) dano = Math.max(1, dano / 2);
        dano = Math.max(0, dano - p.getDefesa());
        p.receberDano(dano*2);
        jogo.adicionarHistorico("Goblin causou " + dano + " de dano em " + p.getNome() + ".");
        double aleatorio = Math.random();
        if (!p.estaVivo() || aleatorio > 0.5) {
            jogo.encerrar("derrota");
            jogo.adicionarHistorico("Você foi derrotado. Fim de jogo!");
        }
    }

    private boolean podeJogar(EstadoJogo jogo) {
        return jogo != null && !jogo.isBatalhaEncerrada();
    }
}
