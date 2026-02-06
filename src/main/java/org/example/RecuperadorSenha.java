package org.example;

public class RecuperadorSenha {

    private Comunicador comunicador;

    public void RecuperadorDeSenha(Comunicador comunicador) {
        this.comunicador = comunicador;
    }

    public RecuperadorSenha(Comunicador comunicador) {
        this.comunicador = comunicador;
    }

    public void recuperar(String email) {
        String mensagem = "Olá, " + email + "! Resetar a senha: ";
        comunicador.enviar(mensagem);
    }

    /*Explicação:
    A classe RecuperadorDeSenha viola o DIP porque depende da implementação concreta ServicoEmail e ainda a instancia internamente, criando um acoplamento rígido
    entre a regra de negócio e o detalhe de envio da mensagem.
    Esse acoplamento traz riscos:
    - dificulta a manutenção, pois qualquer mudança na forma de envio exige alterar o código da classe
    - inflexivel, já que não é possível trocar para SMS ou Email sem modificar a lógica central
    - mistura responsabilidades
     */

}

