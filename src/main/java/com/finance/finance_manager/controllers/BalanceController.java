package com.finance.finance_manager.controllers;

import com.finance.finance_manager.services.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/balance")
public class BalanceController {

    @Autowired
    private BankService bankAccountService;

    @PutMapping
    public void updateBalance(@RequestParam Long id, @RequestParam BigDecimal balance) {}
}
