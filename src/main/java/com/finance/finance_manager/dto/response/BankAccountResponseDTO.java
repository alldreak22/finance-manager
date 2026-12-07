package com.finance.finance_manager.dto.response;

import com.finance.finance_manager.objects.BankAccount;

public record BankAccountResponseDTO(
        String name,
        String account_number,
        AccountHolderResponseDTO accountHolder
) {
    public BankAccountResponseDTO() {
        this("", "", new AccountHolderResponseDTO());
    }

    public static BankAccountResponseDTO fromEntity(BankAccount entity) {
        return new BankAccountResponseDTO(
                entity.getName(),
                entity.getAccount_number(),
                AccountHolderResponseDTO.fromEntity(entity.getAccountHolder())
        );
    }
}
