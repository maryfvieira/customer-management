package org.example.customer.exception;

public class EmailJaCadastradoException extends RegraNegocioException {

    public EmailJaCadastradoException(String email) {
        super("Já existe um cliente cadastrado com o e-mail: " + email);
    }
}
