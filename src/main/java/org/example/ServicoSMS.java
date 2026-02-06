package org.example;

public class ServicoSMS implements Comunicador{

    private final String numeroCelular;

    public ServicoSMS(String numeroCelular) {
        this.numeroCelular = numeroCelular;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS para " + numeroCelular + ": " + mensagem);
    }
}