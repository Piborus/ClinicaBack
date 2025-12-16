package br.ce.clinica.dto.request;

import java.util.Date;

public record PacienteRequest(
        String nome,
        Integer idade,
        String cpf,
        Date dataNascimento,
        String sexo,
        Integer telefone,
        String endereco,
        String email) {
}


