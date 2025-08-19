package com.alura.forohub.dto.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TopicoCrearDTO(
        @NotBlank @Size(max = 200) String titulo,
        @NotBlank String mensaje,
        @NotBlank @Size(max = 150) String autor,
        @NotBlank @Size(max = 150) String curso
) {}