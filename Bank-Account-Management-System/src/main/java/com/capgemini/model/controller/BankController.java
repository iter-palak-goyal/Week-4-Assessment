package com.capgemini.model.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.dto.BankDTO;
import com.capgemini.model.entity.BankEntity;
import com.capgemini.model.service.BankService;

@RestController
public class BankController {

    @Autowired
    BankService accountService;

    @PostMapping("/saveAccount")
    public void saveAccount(@RequestBody BankEntity account) {
        accountService.saveAccount(account);
    }

    @GetMapping("/getAccount/{id}")
    public BankEntity getAccount(@PathVariable Integer id) {
        return accountService.getAccount(id);
    }

    @GetMapping("/getAccounts")
    public List<BankEntity> getAccounts() {
        return accountService.getAccounts();
    }

    @PutMapping("/updateAccount/{id}")
    public BankEntity updateAccount(@PathVariable Integer id,
                                 @RequestBody BankEntity account) {
        return accountService.updateAccount(id, account);
    }

    @DeleteMapping("/deleteAccount/{id}")
    public void deleteAccount(@PathVariable Integer id) {
        accountService.deleteAccount(id);
    }

    
    @PostMapping("/deposit")
    public String deposit(@RequestBody BankDTO request) {
        return accountService.deposit(request);
    }

    
    @PostMapping("/withdraw")
    public String withdraw(@RequestBody BankDTO request) {
        return accountService.withdraw(request);
    }
}