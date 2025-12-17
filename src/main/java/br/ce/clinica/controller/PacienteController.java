package br.ce.clinica.controller;

import br.ce.clinica.dto.response.PaginationDTO;
import br.ce.clinica.entity.Paciente;
import br.ce.clinica.dto.request.PacienteRequest;
import br.ce.clinica.dto.response.PacienteResponseDTO;
import br.ce.clinica.service.impl.PacienteServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/paciente")
@RequiredArgsConstructor
public class PacienteController {

    private final PacienteServiceImpl pacienteServiceImpl;

    @PostMapping
    public ResponseEntity<Paciente> cadastrarPaciente(
            @RequestBody @Valid PacienteRequest pacienteRequest
    ){
        Paciente novoPaciente = pacienteServiceImpl.criarPaciente(pacienteRequest);
        return new ResponseEntity<>(novoPaciente, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<PacienteResponseDTO> buscarPorId(
            @PathVariable UUID id
    ){
        var paciente = pacienteServiceImpl.buscarPacientePorId(id);
        if (paciente != null) {
            return ResponseEntity.ok(paciente);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("{id}")
    public ResponseEntity<PacienteResponseDTO> atualizarPaciente(
            @PathVariable UUID id,
            @RequestBody PacienteRequest pacienteRequest
    ){
        var paciente = pacienteServiceImpl.atualizarPaciente(pacienteRequest, id);
        if (paciente != null) {
            return ResponseEntity.ok(paciente);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletarPaciente(@PathVariable UUID id){
        pacienteServiceImpl.deletarPaciente(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<PaginationDTO<PacienteResponseDTO>> listarPaciente(
            @RequestParam(defaultValue = "0", required = false) Integer page,
            @RequestParam(defaultValue = "10", required = false) Integer size,
            @RequestParam(required = false) String sort,
            @RequestParam(defaultValue = "asc", required = false) String direction,
            @RequestParam(required = false) String field,
            @RequestParam(required = false) String value
    ){
        PaginationDTO<PacienteResponseDTO> result =
                pacienteServiceImpl.listarPacientes(page, size, sort, direction, field, value);

        return ResponseEntity.ok(result);
    }
}
