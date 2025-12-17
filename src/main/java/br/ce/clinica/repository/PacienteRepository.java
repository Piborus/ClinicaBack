package br.ce.clinica.repository;

import br.ce.clinica.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, UUID>, JpaSpecificationExecutor<Paciente> {

    Optional<Paciente> findByCpf(String cpf);

//    @Query("SELECT p FROM Paciente p WHERE " +
//            "(:field IS NULL OR " +
//            "(:field = 'nome' AND p.nome LIKE %:value%) OR " +
//            "(:field = 'cpf' AND p.cpf LIKE %:value%) OR " +
//            "(:field = 'email' AND p.email LIKE %:value%))")
//    Page<Paciente> findByFieldContaining(String field, String value, Pageable pageable);
}
