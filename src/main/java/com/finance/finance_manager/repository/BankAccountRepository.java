package com.finance.finance_manager.repository;

import com.finance.finance_manager.objects.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
}
