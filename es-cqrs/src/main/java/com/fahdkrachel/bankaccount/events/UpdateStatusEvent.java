package com.fahdkrachel.bankaccount.events;

import com.fahdkrachel.bankaccount.enumirations.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor
@Getter
public class UpdateStatusEvent {
    private String accountId;
    private AccountStatus status;
}
