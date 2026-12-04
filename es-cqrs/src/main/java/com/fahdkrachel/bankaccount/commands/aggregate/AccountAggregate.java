package com.fahdkrachel.bankaccount.commands.aggregate;

import com.fahdkrachel.bankaccount.commands.commands.AddAccountCommand;
import com.fahdkrachel.bankaccount.commands.commands.CreditAccountCommand;
import com.fahdkrachel.bankaccount.commands.commands.DebitAccountCommand;
import com.fahdkrachel.bankaccount.commands.commands.UpdateStatusCommand;
import com.fahdkrachel.bankaccount.enumirations.AccountStatus;
import com.fahdkrachel.bankaccount.events.AddAccountEvent;
import com.fahdkrachel.bankaccount.events.CreditAccountEvent;
import com.fahdkrachel.bankaccount.events.DebitAccountEvent;
import com.fahdkrachel.bankaccount.events.UpdateStatusEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Slf4j
@Aggregate
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private String currency;
    private AccountStatus status;

    public AccountAggregate() {
    }

    @CommandHandler
    public AccountAggregate(AddAccountCommand command) {
        log.info("##################### created account event ######################");
        if (command.getInitialBalance() <= 0) throw new RuntimeException("balance must be positive");
        AggregateLifecycle.apply(new AddAccountEvent(
                command.getId(),
                command.getInitialBalance(),
                command.getCurrency(),
                AccountStatus.CREATED
        ));
    }

    @EventSourcingHandler
    public void on(AddAccountEvent addAccountEvent) {
        log.info("##################### created account event ######################");
        this.accountId = addAccountEvent.getAccountId();
        this.balance = addAccountEvent.getBalance();
        this.currency = addAccountEvent.getCurrency();
        this.status = addAccountEvent.getStatus();
        System.out.println("account Id : " +  accountId + " currency : " + currency + " blance : " + balance + " stutus : " + status);
    }

    @CommandHandler
    public void creditHanlder(CreditAccountCommand creditAccountCommand) {
        if (!status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("the account must be active");
        if (creditAccountCommand.getAmount() <= 0) throw new IllegalArgumentException("amount must be positive");
        AggregateLifecycle.apply(new CreditAccountEvent(
                creditAccountCommand.getAccountId(),
                creditAccountCommand.getAmount(),
                creditAccountCommand.getCurrency()
        ));
    }

    @EventSourcingHandler
    public void on(CreditAccountEvent creditAccountEvent) {
        accountId = creditAccountEvent.getAccountId();
        balance += creditAccountEvent.getAmount();
        currency = creditAccountEvent.getCurrency();
        System.out.println("account Id : " +  accountId + "currency : " + currency + " blance : " + balance + " stutus " + status);

    }


    @CommandHandler
    public void handleChangeStatus(UpdateStatusCommand updateStatusCommand) {
        AggregateLifecycle.apply(new UpdateStatusEvent(
                updateStatusCommand.getAccountId(),
                updateStatusCommand.getStatus()
        ));
    }

    @EventSourcingHandler
    public void on(UpdateStatusEvent updateStatusEvent) {
        accountId = updateStatusEvent.getAccountId();
        status = updateStatusEvent.getStatus();
    }

    @CommandHandler
    public void handleDebit(DebitAccountCommand debitAccountCommand) {
        log.info("################# debit command #################");
        if (!status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("the account must be active");
        if (balance < debitAccountCommand.getAmount()) throw new RuntimeException("your solde is insufficient");
        AggregateLifecycle.apply(new DebitAccountEvent(
                debitAccountCommand.getAccountId(),
                debitAccountCommand.getAmount(),
                debitAccountCommand.getCurrency()
        ));
    }

    @EventSourcingHandler
    public void on(DebitAccountEvent debitAccountEvent) {
        accountId = debitAccountEvent.getAccountId();
        currency = debitAccountEvent.getCurrency();
        balance -= debitAccountEvent.getAmount();
        System.out.println("account Id : " +  accountId + "currency : " + currency + " blance : " + balance + " stutus " + status);
    }


}
