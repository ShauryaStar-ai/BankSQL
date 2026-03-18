package com.example.shaurya.BankingSystem.Controllers;

import com.example.shaurya.BankingSystem.Entities.Account;
import com.example.shaurya.BankingSystem.Entities.UserLogin;
import com.example.shaurya.BankingSystem.Service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
public class AccountController {
    private final com.example.shaurya.BankingSystem.Service.AccountService accountService;

    public AccountController(com.example.shaurya.BankingSystem.Service.AccountService accountService) {
        this.accountService = accountService;
    }
    @PostMapping("/open")
    public ResponseEntity<?> openAccount(@RequestBody Account account){
       boolean accountOpened = accountService.openAccount(account);
       if(accountOpened){
           return ResponseEntity.status(201).body("Account opened successfully");
       }
       else{
           return ResponseEntity.status(500).body("Account not opened");
       }
    }
    @PostMapping("/login")
    public ResponseEntity<?> seeTheAccount(@RequestBody UserLogin userLoginInfo){
        String username = userLoginInfo.getUsername();
        String password = userLoginInfo.getPassword();

        Account userAccoount = accountService.seeLoginedUser( username, password);
        if(userAccoount != null){
            return ResponseEntity.status(200).body(userAccoount);
        }
        else{
            return ResponseEntity.status(404).body("User not found");
        }
    }
    @GetMapping("/{account_id}")
    public ResponseEntity<?> doesAccountExists(@PathVariable int account_id){
        Account account = accountService.findAccountById(account_id);
        if(account != null){
            return ResponseEntity.status(200).body(account);
        }
        else{
            return ResponseEntity.status(404).body("Account not found");
        }
    }
    @GetMapping("/checkBalance/{account_id}")
    public ResponseEntity<?> checkBalance(@PathVariable int account_id){
        Account account = accountService.findAccountById(account_id);
        if(account != null){
            return ResponseEntity.status(200).body(account.getBalance());}
        else{
        return ResponseEntity.status(404).body("Account not found");
        }
    }
    @PostMapping("/addMoney/{account_id}")
    public ResponseEntity<?> addMoney(@PathVariable int account_id, @RequestBody double amount){
        boolean moneyAdded = accountService.addMoneyToAccount(account_id,amount);
        if(moneyAdded){
            return ResponseEntity.status(200).body("Money added successfully");
        }
        else{
            return ResponseEntity.status(404).body("Money not added");

        }
    }

    @PostMapping("/removeMoney/{account_id}")
    public ResponseEntity<?> removeMoney(@PathVariable int account_id, @RequestBody double amount){
        boolean moneyAdded = accountService.removeMoneyToAccount(account_id,amount);
        if(moneyAdded){
            return ResponseEntity.status(200).body("Money removed successfully");
        }
        else{
            return ResponseEntity.status(404).body("Money not removed");

        }
    }
    @PostMapping("/transferMoney")
    public ResponseEntity<?> transferMoney(@RequestBody com.example.shaurya.BankingSystem.Entities.TransferRequest transferRequest){
        boolean success = accountService.transferMoney(
                transferRequest.getFromAccountId(),
                transferRequest.getToAccountId(),
                transferRequest.getAmount()
        );

        if(success){
            return ResponseEntity.status(200).body("Money transferred successfully");
        }
        else{
            return ResponseEntity.status(400).body("Transfer failed (Insufficient funds or invalid accounts)");
        }
    }


}
