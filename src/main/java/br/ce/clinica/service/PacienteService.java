package br.ce.clinica.service;

import br.ce.clinica.dto.request.PacienteRequest;
import br.ce.clinica.dto.response.PacienteResponseDTO;
import br.ce.clinica.dto.response.PaginationDTO;
import br.ce.clinica.entity.Paciente;

import java.util.UUID;

public interface PacienteService {

    public Paciente criarPaciente(PacienteRequest paciente);

    public PacienteResponseDTO buscarPacientePorId(UUID id);

    public PacienteResponseDTO atualizarPaciente(PacienteRequest pacienteRequest, UUID id);

    public void deletarPaciente(UUID id);

    public PaginationDTO<PacienteResponseDTO> listarPacientes(Integer page, Integer size, String sort, String direction, String search);
}
