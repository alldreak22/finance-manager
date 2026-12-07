package com.finance.finance_manager.controllers;

import com.finance.finance_manager.dto.BankAccountRequestDTO;
import com.finance.finance_manager.dto.BankAccountResponseDTO;
import com.finance.finance_manager.objects.BankAccount;
import com.finance.finance_manager.services.BankService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank_account")
public class BankAccountController {

    @Autowired
    private BankService registerService;

    @GetMapping("/{id}")
    public BankAccountResponseDTO getBankAccount(@PathVariable Long id, HttpServletResponse response) {
        return new BankAccountResponseDTO();
    }

    @PostMapping
    public BankAccountResponseDTO registerBankAccount(@Valid  @RequestBody BankAccountRequestDTO bankAccount) {
        return registerService.registerBankAccount(bankAccount);
    }

    @PutMapping("/{id}")
    public void editBankAccount(@PathVariable Long id, @RequestBody BankAccount bankAccount) {}

    @DeleteMapping("/{id}")
    public void deleteBankAccount(@PathVariable Long id) {}
}
