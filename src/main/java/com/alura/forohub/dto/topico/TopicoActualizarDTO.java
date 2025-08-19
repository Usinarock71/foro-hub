package com.alura.forohub.dto.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TopicoActualizarDTO(
        @NotBlank @Size(max = 200) Strin
