package br.ce.clinica.service;

import br.ce.clinica.dto.request.PacienteRequest;
import br.ce.clinica.dto.response.PacienteResponseDTO;
import br.ce.clinica.dto.response.PaginationDTO;
import br.ce.clinica.entity.Paciente;

import java.util.UUID;

public interface PacienteService {

     Paciente criarPaciente(PacienteRequest paciente);

     PacienteResponseDTO buscarPacientePorId(UUID id);

     PacienteResponseDTO atualizarPaciente(PacienteRequest pacienteRequest, UUID id);

     void deletarPaciente(UUID id);

     PaginationDTO<PacienteResponseDTO> listarPacientes(Integer page, Integer size, String sort, String direction, String field, String value);
}
