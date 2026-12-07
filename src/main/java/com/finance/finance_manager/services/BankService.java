package com.finance.finance_manager.services;

import com.finance.finance_manager.dto.request.BankAccountRequestDTO;
import com.finance.finance_manager.dto.response.BankAccountResponseDTO;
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
        accountHolderRepository.save(AccountHolder.fromResquest(request.accountHolder()));
        BankAccount bankAccount = bankAccountRepository.save(BankAccount.fromResquest(request));
        return BankAccountResponseDTO.fromEntity(bankAccount);
    }

    public BankAccountResponseDTO findBankAccountById(Long id) {
        BankAccount bankAccount = bankAccountRepository.findById(id).orElse(null);
        if (bankAccount == null) return null;
        return BankAccountResponseDTO.fromEntity(bankAccount);
    }

    @Transactional
    public BankAccountResponseDTO updateBankAccount(Long id, BankAccountRequestDTO request) {
        BankAccount bankAccount = bankAccountRepository.findById(id).orElse(null);
        if (bankAccount == null) return null;

        bankAccount.setName(request.name());
        bankAccount.setAccount_number(request.account_number());

        bankAccountRepository.save(bankAccount);
        return BankAccountResponseDTO.fromEntity(bankAccount);
    }

    @Transactional
    public void deleteBankAccountById(Long id) {
        bankAccountRepository.deleteById(id);
    }

}
