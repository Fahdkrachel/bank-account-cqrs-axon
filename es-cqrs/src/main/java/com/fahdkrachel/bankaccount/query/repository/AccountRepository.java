package com.fahdkrachel.bankaccount.query.repository;

import com.fahdkrachel.bankaccount.query.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
