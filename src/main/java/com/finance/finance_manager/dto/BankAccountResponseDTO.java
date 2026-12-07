package com.finance.finance_manager.dto;

import com.finance.finance_manager.objects.AccountHolder;
import com.finance.finance_manager.objects.BankAccount;

public record BankAccountResponseDTO(
        String name,
        String account_number,
        AccountHolder accountHolder
) {
    public BankAccountResponseDTO() {
        this("", "", new AccountHolder());
    }

    public static BankAccountResponseDTO fromEntity(BankAccount bankAccount) {
        return  new BankAccountResponseDTO(
                bankAccount.getName(),
                bankAccount.getAccount_number(),
                bankAccount.getAccountHolder()
        );
    }
}
