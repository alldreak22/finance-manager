package com.finance.finance_manager.objects;

import com.finance.finance_manager.dto.request.AccountHolderRequestDTO;
import com.finance.finance_manager.dto.request.BankAccountRequestDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;
import org.jspecify.annotations.NonNull;

@Entity
@Table(name = "accountHolder")
public class AccountHolder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank
    private String name;

    @CPF
    @Column
    @NotNull
    private String cpf;

    @Email
    @Column
    @NotNull
    private String email;

    public AccountHolder() {}

    public AccountHolder(String name, String cpf, String email) {
        this.name = name;
        this.cpf = cpf;
        this.email = email;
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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public static @NonNull AccountHolder fromResquest(AccountHolderRequestDTO request) {
        return new AccountHolder(request.name(), request.cpf(), request.email());
    }
}
