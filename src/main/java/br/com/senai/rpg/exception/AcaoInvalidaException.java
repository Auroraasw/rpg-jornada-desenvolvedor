package br.com.senai.rpg.exception;

// DESAFIO: utilizar esta exceção quando uma ação não puder ser executada.
public class AcaoInvalidaException extends RuntimeException {
    public AcaoInvalidaException(String mensagem) { super(mensagem); }

}
