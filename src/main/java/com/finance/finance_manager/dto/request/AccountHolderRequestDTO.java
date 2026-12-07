package com.finance.finance_manager.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

public record AccountHolderRequestDTO(
        @NotBlank String name,
        @NotNull @CPF String cpf,
        @NotNull @Email String email
) {}
