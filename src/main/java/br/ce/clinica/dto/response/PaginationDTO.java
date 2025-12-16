package br.ce.clinica.dto.response;



import org.springframework.data.domain.Page;

import java.util.List;

public record PaginationDTO<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages
) {

    public static <T> PaginationDTO<T> from(Page<T> page) {
        return new PaginationDTO<>(
                page.getContent(),
                page.getSize(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }
}
