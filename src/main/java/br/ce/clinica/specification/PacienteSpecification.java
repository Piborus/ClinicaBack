package br.ce.clinica.specification;

import br.ce.clinica.entity.Paciente;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.ObjectUtils;

import java.sql.Date;
import java.util.ArrayList;
import java.util.UUID;

public class PacienteSpecification {

   public static Specification<Paciente> search(String texto) {
       return (root, query, cb) -> {
           if (texto == null || texto.isBlank()) {
               return cb.conjunction();
           }

           String pattern = "%" + texto + "%";
           ArrayList<Predicate> predicates = new ArrayList<>();

           if (texto.matches("\\d+")) {
               predicates.add(cb.equal(root.get("idade"), texto));
               predicates.add(cb.equal(root.get("telefone"), texto));
           }

           predicates.add(cb.like(cb.lower(root.get("nome")), pattern));
           predicates.add(cb.like(cb.lower(root.get("cpf")), pattern));
           predicates.add(cb.like(cb.lower(root.get("sexo")), pattern));
           predicates.add(cb.like(cb.lower(root.get("endereco")), pattern));
           predicates.add(cb.like(cb.lower(root.get("email")), pattern));
           return cb.or(predicates.toArray(new Predicate[0]));
       };
   }

   public static Specification<Paciente> byField(String field, String value) {
       return (root, query, cb) -> {

           if (ObjectUtils.isEmpty(value) || ObjectUtils.isEmpty(field)) {
               return cb.conjunction();
           }

           return switch (field) {

               case "id" ->
                       cb.equal(root.get("id"), UUID.fromString(value));

               case "nome", "cpf", "sexo", "endereco", "email" ->
                       cb.like(
                               cb.lower(root.get(field)),
                               "%" + value.toLowerCase() + "%"
                       );

               case "idade", "telefone" ->
                       cb.equal(
                               root.get(field),
                               Integer.valueOf(value)
                       );

               case "dataNascimento" ->
                       cb.equal(
                               root.get(field),
                               Date.valueOf(value)
                       );

               default -> cb.conjunction();
           };
       };
   }
}


