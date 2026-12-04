package com.fahdkrachel.bankaccount.commands.commands;

import com.fahdkrachel.bankaccount.enumirations.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor @Getter @NoArgsConstructor
public class UpdateStatusCommand {
    @TargetAggregateIdentifier
    private String accountId;
    private AccountStatus status;
}
