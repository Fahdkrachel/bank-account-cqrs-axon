package com.fahdkrachel.bankaccount.query.handlers;

import com.fahdkrachel.bankaccount.query.entity.Account;
import com.fahdkrachel.bankaccount.query.entity.AccountOperation;
import com.fahdkrachel.bankaccount.query.querys.GetAllAccountQuery;
import com.fahdkrachel.bankaccount.query.querys.GetAllOperations;
import com.fahdkrachel.bankaccount.query.repository.AccountRepository;
import com.fahdkrachel.bankaccount.query.repository.OperationRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AccountQueryHandler {

    private final AccountRepository accountRepository;
    private final OperationRepository operationRepository;

    @QueryHandler
    public List<Account> getAllAccounts(GetAllAccountQuery getAllAccountQuery) {
        return accountRepository.findAll();
    }

    @QueryHandler
    public List<AccountOperation> getAllOpeartionsByAccountId(GetAllOperations getAllOperations) {
        return operationRepository.findAllByAccount_AccountId(getAllOperations.accountId());
    }
}
