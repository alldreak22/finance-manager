package com.finance.finance_manager.objects;

import java.math.BigDecimal;

public class AccountBalance {

    private BankAccount bankAccount;
    private BigDecimal balance;

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
