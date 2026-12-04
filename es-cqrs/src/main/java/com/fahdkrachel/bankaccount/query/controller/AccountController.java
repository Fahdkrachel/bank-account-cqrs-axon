package com.fahdkrachel.bankaccount.query.controller;

import com.fahdkrachel.bankaccount.query.entity.Account;
import com.fahdkrachel.bankaccount.query.entity.AccountOperation;
import com.fahdkrachel.bankaccount.query.querys.GetAllAccountQuery;
import com.fahdkrachel.bankaccount.query.querys.GetAllOperations;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Account>> getAllAccount() {
        CompletableFuture<List<Account>> response = queryGateway.query(new GetAllAccountQuery(), ResponseTypes.multipleInstancesOf(Account.class));
        return response;
    }

    @GetMapping("/{accountId}/operations")
    public CompletableFuture<List<AccountOperation>> getAllOperationsByAccountId(@PathVariable String accountId) {
        CompletableFuture<List<AccountOperation>> result = queryGateway.query(new GetAllOperations(accountId), ResponseTypes.multipleInstancesOf(AccountOperation.class));
        return result;
    }
}
