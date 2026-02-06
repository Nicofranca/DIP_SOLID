package org.example;

public class ServicoEmail implements Comunicador{

    private final String destinatarioEmail;

    public ServicoEmail(String destinatarioEmail) {
        this.destinatarioEmail = destinatarioEmail;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando E-mail SMTP para " + destinatarioEmail + ": " + mensagem);
    }

}
