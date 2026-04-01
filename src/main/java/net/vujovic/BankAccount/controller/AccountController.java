package net.vujovic.BankAccount.controller;

import net.vujovic.BankAccount.entity.Account;
import net.vujovic.BankAccount.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<Account> saveAccount (@RequestBody Account account){
        return new ResponseEntity<Account>(accountService.saveAcc(account), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Account> getAllAccounts(){
        return accountService.getAllAccs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable("id") long id){
        return new ResponseEntity<Account>(accountService.getAccById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccountById(@PathVariable("id") long id, @RequestBody Account account){
        return new ResponseEntity<Account>(accountService.updateAccById(id, account), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteccountById(@PathVariable("id") long id){
        accountService.dellAccById(id);
        return new ResponseEntity<String>("You successfully deleted an account!", HttpStatus.OK);
    }
}

//HTTP status kodovi:
// 200 -> sve OK
// 201 -> nesto je kreirano, takodje je i OK
// 204 -> uspjesno ali bez sadrzaja tj. body-ja
// 400 -> poslat je los zahtjev
// 404 -> resurs ne postoji
// 500 -> server je pogrijesio (bug)

//GET(200 ili 404); POST(201 ili 400); PUT(200, 204 ili 404);
//DELETE(200, 204 ili 404)