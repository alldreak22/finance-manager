package com.finance.finance_manager.objects;

import com.finance.finance_manager.dto.request.BankAccountRequestDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NonNull;

@Entity
@Table(name = "bankAccount")
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank
    private String name;

    @Column(unique = true)
    @NotNull
    private String account_number;

    @ManyToOne
    @JoinColumn(name = "account_holder_id")
    @NotNull
    private AccountHolder accountHolder;

    public BankAccount() {}

    public BankAccount(String name, String account_number, AccountHolder accountHolder) {
        this.name = name;
        this.account_number = account_number;
        this.accountHolder = accountHolder;
    }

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

    public AccountHolder getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(AccountHolder accountHolder) {
        this.accountHolder = accountHolder;
    }

    public static @NonNull BankAccount fromResquest(BankAccountRequestDTO request) {
        return new BankAccount(request.name(), request.account_number(), AccountHolder.fromResquest(request.accountHolder()));
    }

}
