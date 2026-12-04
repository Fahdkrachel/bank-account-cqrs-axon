package com.fahdkrachel.bankaccount.events;

import com.fahdkrachel.bankaccount.enumirations.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AddAccountEvent {
    private String accountId;
    private double balance;
    private String currency;
    private AccountStatus status;
}
