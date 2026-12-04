package com.fahdkrachel.bankaccount.query.repository;

import com.fahdkrachel.bankaccount.query.entity.AccountOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperationRepository extends JpaRepository<AccountOperation, String> {
    List<AccountOperation> findAllByAccount_AccountId(String accountAccountId);
}
