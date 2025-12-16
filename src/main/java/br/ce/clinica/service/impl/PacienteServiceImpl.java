package br.ce.clinica.service.impl;

import br.ce.clinica.dto.response.PaginationDTO;
import br.ce.clinica.entity.Paciente;
import br.ce.clinica.dto.request.PacienteRequest;
import br.ce.clinica.dto.response.PacienteResponseDTO;
import br.ce.clinica.repository.PacienteRepository;
import br.ce.clinica.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class PacienteServiceImpl implements PacienteService {

   @Autowired
    private PacienteRepository pacienteRepository;


    @Override
    public Paciente criarPaciente(PacienteRequest paciente) {
        Optional<Paciente> pacienteExiste = pacienteRepository.findByCpf(paciente.cpf());
        if (pacienteExiste.isPresent()){
            throw new RuntimeException("CPF ja cadastrado");
        }
        Paciente novoPaciente = new Paciente();
        novoPaciente.setNome(paciente.nome());
        novoPaciente.setIdade(paciente.idade());
        novoPaciente.setCpf(paciente.cpf());
        novoPaciente.setDataNascimento(paciente.dataNascimento());
        novoPaciente.setSexo(paciente.sexo());
        novoPaciente.setTelefone(paciente.telefone());
        novoPaciente.setEndereco(paciente.endereco());
        novoPaciente.setEmail(paciente.email());

        return pacienteRepository.save(novoPaciente);
    }

    @Override
    public PacienteResponseDTO buscarPacientePorId(UUID id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente nao encontrado"));
        return PacienteResponseDTO.fromEntity(paciente);
    }

    @Override
    public PacienteResponseDTO atualizarPaciente(PacienteRequest pacienteRequest, UUID id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente nao encontrado"));

        if (pacienteRequest.nome() != null) {
            paciente.setNome(pacienteRequest.nome());
        }
        if (pacienteRequest.idade() != null) {
            paciente.setIdade(pacienteRequest.idade());
        }
        if (pacienteRequest.cpf() != null) {
            paciente.setCpf(pacienteRequest.cpf());
        }
        if (pacienteRequest.dataNascimento() != null) {
            paciente.setDataNascimento(pacienteRequest.dataNascimento());
        }
        if (pacienteRequest.sexo() != null) {
            paciente.setSexo(pacienteRequest.sexo());
        }
        if (pacienteRequest.telefone() != null) {
            paciente.setTelefone(pacienteRequest.telefone());
        }
        if (pacienteRequest.endereco() != null) {
            paciente.setEndereco(pacienteRequest.endereco());
        }
        if (pacienteRequest.email() != null) {
            paciente.setEmail(pacienteRequest.email());
        }
        return PacienteResponseDTO.fromEntity(pacienteRepository.save(paciente));

    }

    @Override
    public void deletarPaciente(UUID id) {
        pacienteRepository.deleteById(id);
    }

    @Override
    public PaginationDTO<PacienteResponseDTO> listarPacientes(
            Integer page,
            Integer size,
            String sort,
            String direction,
            String search) {
        return null;
    }


}
