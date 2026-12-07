package com.finance.finance_manager.dto;

import com.finance.finance_manager.objects.AccountHolder;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BankAccountRequestDTO(
        @NotBlank String name,
        @NotNull String account_number,
        @NotNull @Valid AccountHolder accountHolder
) {}
