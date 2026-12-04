package com.fahdkrachel.bankaccount.commands.dtos;

import com.fahdkrachel.bankaccount.enumirations.AccountStatus;

public record UpdateAccountDTO(String accountId, AccountStatus status) {
}
