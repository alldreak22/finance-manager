package com.finance.finance_manager.dto.response;

import com.finance.finance_manager.objects.AccountHolder;

public record AccountHolderResponseDTO(
        String name,
        String cpf,
        String email
) {
    public AccountHolderResponseDTO() {
        this("", "", "");
    }

    public static AccountHolderResponseDTO fromEntity(AccountHolder entity) {
        return new AccountHolderResponseDTO(entity.getName(), entity.getCpf(), entity.getEmail());
    }
}
