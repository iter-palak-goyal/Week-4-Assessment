package com.capgemini.model.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.capgemini.model.dto.BankDTO;
import com.capgemini.model.entity.BankEntity;
import com.capgemini.model.repository.BankRepository;

@Service
public class BankService {

    @Autowired
    BankRepository accountRepository;

    // CREATE
    public void saveAccount(BankEntity account) {
        if (account.getBalance() < 0) {
            throw new RuntimeException("Balance cannot be negative");
        }
        accountRepository.save(account);
    }

    // GET ONE
    public BankEntity getAccount(Integer id) {
        return accountRepository.findById(id).get();
    }

    // GET ALL
    public List<BankEntity> getAccounts() {
        return accountRepository.findAll();
    }

    // UPDATE
    public BankEntity updateAccount(Integer id, BankEntity newAccount) {
    	BankEntity existing = accountRepository.findById(id).get();

        if (newAccount.getBalance() < 0) {
            throw new RuntimeException("Balance cannot be negative");
        }

        existing.setAccountHolderName(newAccount.getAccountHolderName());
        existing.setBalance(newAccount.getBalance());

        return accountRepository.save(existing);
    }

    // DELETE
    public void deleteAccount(Integer id) {
        accountRepository.deleteById(id);
    }

   
    public String deposit(BankDTO request) {
    	BankEntity account = accountRepository.findById(request.getAccountId()).get();

        if (request.getAmount() <= 0) {
            throw new RuntimeException("Invalid amount");
        }

        account.setBalance(account.getBalance() + request.getAmount());

        accountRepository.save(account);

        return "Deposit successful. Updated Balance: " + account.getBalance();
    }

   
    public String withdraw(BankDTO request) {
    	BankEntity account = accountRepository.findById(request.getAccountId()).get();

        if (request.getAmount() <= 0) {
            throw new RuntimeException("Invalid amount");
        }

        if (request.getAmount() > account.getBalance()) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - request.getAmount());

        accountRepository.save(account);

        return "Withdrawal successful. Updated Balance: " + account.getBalance();
    }
}
