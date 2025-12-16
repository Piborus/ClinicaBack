package br.ce.clinica.dto.response;

import br.ce.clinica.entity.Paciente;

import java.util.Date;
import java.util.UUID;

public record PacienteResponseDTO(
        UUID id,
        String nome,
        Integer idade,
        String cpf,
        Date dataNascimento,
        String sexo,
        Integer telefone,
        String endereco,
        String email){

    public static PacienteResponseDTO fromEntity(Paciente paciente) {
        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNome(),
                paciente.getIdade(),
                paciente.getCpf(),
                paciente.getDataNascimento(),
                paciente.getSexo(),
                paciente.getTelefone(),
                paciente.getEndereco(),
                paciente.getEmail()
        );
    }
}

