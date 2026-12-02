# RPG — A Jornada

Projeto didático para revisão de Java e POO. A interface JSP/CSS é fornecida pronta e **não deve ser modificada pelos alunos**. Todo desafio é resolvido nas classes Java.

## Ambiente
- JDK 17+
- Maven 3.9+
- Apache Tomcat 10.1+
- IDE com suporte a Maven

## Executar
1. Abra o projeto como Maven.
2. Execute `mvn clean package`.
3. Copie `target/rpg.war` para `tomcat/webapps`.
4. Inicie o Tomcat e abra `http://localhost:8080/rpg/`.

## Regra para os alunos
Não editar `src/main/webapp/` (JSP e CSS). Os formulários já enviam ações para `jogo.jsp`. A JSP encaminha cada ação para `JogoService`; o serviço chama os modelos. Os alunos implementam ou ampliam as classes em `src/main/java/`.

## Contrato entre JSP e Java
A JSP espera que `EstadoJogo` exponha os getters utilizados nela e que `JogoService.executarAcao(EstadoJogo, String)` trate as ações:
- `atacar`
- `defender`
- `fugir`
- `usarPocao`
- `usarHabilidade`
- `comprarPocao`
- `reiniciar` (tratada pela JSP, para limpar a sessão)

As ações futuras já aparecem na interface, mas podem estar bloqueadas ou informar que ainda não foram implementadas. Não altere os nomes das ações sem atualizar o contrato (a proposta é não editar JSP).

## Estrutura
- `model/`: estado e entidades do jogo.
- `service/`: regras e orquestração das ações.
- `exception/`: exceções de domínio para os desafios.
- `webapp/`: interface pronta; não editar.

## JSP sem Servlet manual
Não há classe `HttpServlet` implementada pelo aluno. Os formulários enviam dados para a própria JSP. O Tomcat utiliza internamente a infraestrutura Servlet para executar JSP, o que é normal.

## Nota ao professor
O pacote é um ponto de partida didático. A mecânica básica de combate está funcional; XP, evolução, poções, habilidades, loja e outros inimigos são extensões propostas. Faça `mvn clean package` e teste no Tomcat antes de distribuir.
