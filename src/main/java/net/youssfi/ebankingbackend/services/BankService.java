package net.youssfi.ebankingbackend.services;

import jakarta.transaction.Transactional;
import net.youssfi.ebankingbackend.entities.BankAccount;
import net.youssfi.ebankingbackend.entities.CurrentAccount;
import net.youssfi.ebankingbackend.entities.SavingAccount;
import net.youssfi.ebankingbackend.repositories.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class BankService {
    @Autowired
    private BankAccountRepository bankAccountRepository;
    public void consulter() {
        BankAccount bankAccount=
                bankAccountRepository.findById("50dec646-d3c5-431a-8e39-4c3f48f12796").orElse(null);
        if (bankAccount!=null) {
            System.out.println("***********************");
            System.out.println(bankAccount.getId());
            System.out.println(bankAccount.getBalance());
            System.out.println(bankAccount.getStatus());
            System.out.println((bankAccount.getCreatedAt()));
            System.out.println(bankAccount.getCustomer().getName());

            if (bankAccount instanceof CurrentAccount) {
                System.out.println("Over Draft=>" + ((CurrentAccount)bankAccount).getOverDraft());
            } else if (bankAccount instanceof SavingAccount) {
                System.out.println("Rate=>" + ((SavingAccount)bankAccount).getInterestRate());
            }
            bankAccount.getAccountOperations().forEach(op -> {
                System.out.println(op.getType() + "\t" + op.getOperationDate() + "\t" + op.getAmount());
            });
        }

    }
}
