package com.finance.finance_manager.services;

import com.finance.finance_manager.dto.BankAccountRequestDTO;
import com.finance.finance_manager.dto.BankAccountResponseDTO;
import com.finance.finance_manager.objects.AccountHolder;
import com.finance.finance_manager.objects.BankAccount;
import com.finance.finance_manager.repository.AccountHolderRepository;
import com.finance.finance_manager.repository.BankAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class BankService {

    private final BankAccountRepository bankAccountRepository;
    private final AccountHolderRepository accountHolderRepository;

    public BankService(BankAccountRepository bankAccountRepository, AccountHolderRepository accountHolderRepository) {
        this.bankAccountRepository = bankAccountRepository;
        this.accountHolderRepository = accountHolderRepository;
    }

    @Transactional
    public BankAccountResponseDTO registerBankAccount(BankAccountRequestDTO request) {
        accountHolderRepository.save(request.accountHolder());
        BankAccount account = bankAccountRepository.save(BankAccount.fromResquest(request));
        return BankAccountResponseDTO.fromEntity(account);
    }

}
