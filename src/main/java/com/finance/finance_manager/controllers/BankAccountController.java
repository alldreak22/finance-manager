package com.finance.finance_manager.controllers;

import com.finance.finance_manager.dto.request.BankAccountRequestDTO;
import com.finance.finance_manager.dto.response.BankAccountResponseDTO;
import com.finance.finance_manager.objects.BankAccount;
import com.finance.finance_manager.services.BankService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank_account")
public class BankAccountController {

    @Autowired
    private BankService service;

    @GetMapping("/{id}")
    public BankAccountResponseDTO getBankAccount(@PathVariable Long id) {
        return service.findBankAccountById(id);
    }

    @PostMapping
    public BankAccountResponseDTO registerBankAccount(@Valid  @RequestBody BankAccountRequestDTO bankAccount) {
        return service.registerBankAccount(bankAccount);
    }

    @PutMapping("/{id}")
    public BankAccountResponseDTO editBankAccount(@PathVariable Long id, @RequestBody BankAccountRequestDTO bankAccount) {
        return service.updateBankAccount(id, bankAccount);
    }

    @DeleteMapping("/{id}")
    public void deleteBankAccount(@PathVariable Long id) {
        service.deleteBankAccountById(id);
    }
}
