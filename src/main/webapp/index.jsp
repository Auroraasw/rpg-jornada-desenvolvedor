<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
if ("POST".equalsIgnoreCase(request.getMethod())) {
    String nome = request.getParameter("nome");
    if (nome == null || nome.trim().isEmpty()) request.setAttribute("erro", "Digite um nome para seu personagem.");
    else {
        nome = nome.trim();
        if (nome.length() > 18) nome = nome.substring(0, 18);
        session.setAttribute("jogo", new br.com.senai.rpg.model.EstadoJogo(nome));
        response.sendRedirect("jogo.jsp"); return;
    }
}
%>
<!DOCTYPE html><html lang="pt-BR"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>RPG — A Jornada </title><link rel="stylesheet" href="css/style.css"></head>
<body class="landing"><main class="intro-card"><div class="eyebrow">UMA AVENTURA EM JAVA</div><h1>A Jornada</h1>
<p class="lead">Uma aventura começa com uma decisão. Sua primeira missão é sobreviver ao encontro com o Goblin.</p>
<% if (request.getAttribute("erro") != null) { %><div class="alert"><%= request.getAttribute("erro") %></div><% } %>
<form method="post" action="index.jsp" class="start-form"><label for="nome">Nome do aventureiro</label><input id="nome" name="nome" maxlength="18" placeholder="Ex.: Ada" required><button class="button primary" type="submit">Iniciar aventura</button></form>
<div class="feature-row"><span>COMBATE POR TURNOS</span><span>•</span><span>EVOLUA SEU PERSONAGEM</span></div></main></body></html>
