<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="br.com.senai.rpg.model.EstadoJogo" %>
<%@ page import="br.com.senai.rpg.service.JogoService" %>
<%
EstadoJogo jogo = (EstadoJogo) session.getAttribute("jogo");
if (jogo == null) { response.sendRedirect("index.jsp"); return; }
if ("POST".equalsIgnoreCase(request.getMethod())) {
    String acao = request.getParameter("acao");
    if ("reiniciar".equals(acao)) { session.removeAttribute("jogo"); response.sendRedirect("index.jsp"); return; }
    new JogoService().executarAcao(jogo, acao);
    response.sendRedirect("jogo.jsp"); return;
}
int hp = (int)(jogo.getPersonagem().getVida() * 100.0 / jogo.getPersonagem().getVidaMaxima());
int hm = (int)(jogo.getMonstro().getVida() * 100.0 / jogo.getMonstro().getVidaMaxima());
%>
<!DOCTYPE html><html lang="pt-BR"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Batalha — A Jornada</title><link rel="stylesheet" href="css/style.css"></head>
<body class="game-body"><header class="topbar"><a class="brand" href="index.jsp">A JORNADA</a><span class="chapter">CAPÍTULO 01 / A FLORESTA SOMBRIA</span><form method="post"><button class="button subtle small" name="acao" value="reiniciar">Nova partida</button></form></header>
<main class="game-layout"><section class="battle-panel"><div class="section-kicker">ENCONTRO INESPERADO</div>
<div class="arena"><div class="arena-label">FLORESTA SOMBRIA · NÍVEL 1</div><div class="combatants">
<div class="combatant"><div class="sprite hero-sprite">♟</div><strong><%= jogo.getPersonagem().getNome() %></strong><span class="muted">Aventureiro</span></div><div class="versus">VS</div>
<div class="combatant"><div class="sprite enemy-sprite">☠</div><strong><%= jogo.getMonstro().getNome() %></strong><span class="muted">Criatura hostil</span></div></div><div class="arena-caption">O silêncio da floresta é interrompido por um rosnado...</div></div>
<div class="status-grid"><div class="status-card"><div class="status-heading"><span>VIDA — <%= jogo.getPersonagem().getNome() %></span><b><%= jogo.getPersonagem().getVida() %>/<%= jogo.getPersonagem().getVidaMaxima() %></b></div><div class="bar"><div class="bar-fill health" style="width:<%= hp %>%"></div></div><div class="stat-line"><span>ATQ <%= jogo.getPersonagem().getAtaque() %></span><span>DEF <%= jogo.getPersonagem().getDefesa() %></span><span>NÍVEL <%= jogo.getPersonagem().getNivel() %></span></div></div>
<div class="status-card"><div class="status-heading"><span>VIDA — <%= jogo.getMonstro().getNome() %></span><b><%= jogo.getMonstro().getVida() %>/<%= jogo.getMonstro().getVidaMaxima() %></b></div><div class="bar"><div class="bar-fill monster" style="width:<%= hm %>%"></div></div><div class="stat-line"><span>ATQ <%= jogo.getMonstro().getAtaque() %></span><span>RECOMPENSA <%= jogo.getMonstro().getExperienciaRecompensa() %> XP</span></div></div></div>
<div class="actions"><div><div class="section-kicker">SUA VEZ</div><h2>O que você vai fazer?</h2><p class="muted"><%= jogo.getMensagemInterface() %></p></div>
<% if (!jogo.isBatalhaEncerrada()) { %><form method="post" class="action-buttons">
<button class="button primary" name="acao" value="atacar">Atacar</button><button class="button secondary" name="acao" value="defender">Defender</button><button class="button ghost" name="acao" value="fugir">Fugir</button>
<button class="button secondary" name="acao" value="usarPocao">Usar poção (<%= jogo.getInventario().getQuantidadePocoes() %>)</button><button class="button ghost" name="acao" value="usarHabilidade">Habilidade</button>
</form><% } else { %><div class="result-box <%= "vitória".equals(jogo.getResultado()) ? "success" : "warning" %>"><strong><%= "vitória".equals(jogo.getResultado()) ? "Vitória!" : ("derrota".equals(jogo.getResultado()) ? "Fim de jogo" : "Você escapou!") %></strong><span>Você pode iniciar uma nova partida.</span><form method="post"><button class="button primary" name="acao" value="reiniciar">Jogar novamente</button></form></div><% } %>
</div></section><aside class="side-panel"><div class="side-card"><div class="section-kicker">DIÁRIO DA AVENTURA</div><h3>Histórico</h3><div class="log-list"><% for (String evento : jogo.getHistorico()) { %><div class="log-entry"><span class="log-dot"></span><p><%= evento %></p></div><% } %></div></div>
<div class="side-card"><div class="section-kicker">PERSONAGEM</div><h3><%= jogo.getPersonagem().getNome() %></h3><div class="character-level">NÍVEL <strong><%= jogo.getPersonagem().getNivel() %></strong></div><div class="mini-stats"><div><span>EXPERIÊNCIA</span><b><%= jogo.getPersonagem().getExperiencia() %> XP</b></div><div><span>MOEDAS</span><b><%= jogo.getPersonagem().getMoedas() %></b></div><div><span>POÇÕES</span><b><%= jogo.getInventario().getQuantidadePocoes() %></b></div></div>
<form method="post" class="shop-form"><button class="button ghost" name="acao" value="comprarPocao" <%= jogo.isBatalhaEncerrada() ? "disabled" : "" %>>Comprar poção · 10 moedas</button></form></div></aside></main><footer class="footer">PROJETO EDUCACIONAL · JAVA 17 · JSP · TOMCAT 10.1</footer></body></html>
