package com.finance.finance_manager.repository;

import com.finance.finance_manager.objects.AccountHolder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountHolderRepository extends JpaRepository<AccountHolder, Long> {
}
