package com.finance.finance_manager.objects;

import org.springframework.data.annotation.Id;

public class BankAccount {

    @Id
    private Long id;
    private String name;
    private String account_number;
    private AccountHolder person;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccount_number() {
        return account_number;
    }

    public void setAccount_number(String account_number) {
        this.account_number = account_number;
    }

    public AccountHolder getPerson() {
        return person;
    }

    public void setPerson(AccountHolder person) {
        this.person = person;
    }
}
