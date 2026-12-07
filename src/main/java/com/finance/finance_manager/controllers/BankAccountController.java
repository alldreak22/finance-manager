package com.finance.finance_manager.controllers;

import com.finance.finance_manager.objects.BankAccount;
import com.finance.finance_manager.services.BankService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank_account")
public class BankAccountController {

    @Autowired
    private BankService registerService;

    @GetMapping("/{id}")
    public BankAccount getBankAccount(@PathVariable Long id, HttpServletResponse response) {
        return new BankAccount();
    }

    @PostMapping
    public BankAccount registerBankAccount(@RequestBody BankAccount bankAccount) {
        return bankAccount;
    }

    @PutMapping("/{id}")
    public void editBankAccount(@PathVariable Long id, @RequestBody BankAccount bankAccount) {}

    @DeleteMapping("/{id}")
    public void deleteBankAccount(@PathVariable Long id) {}
}
