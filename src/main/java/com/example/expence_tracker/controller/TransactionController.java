package com.example.expence_tracker.controller;

import com.example.expence_tracker.entity.Transaction;
import com.example.expence_tracker.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transaction")
@CrossOrigin(origins = "http://localhost:5173")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;
    @PostMapping("/insert")
    public Transaction save(@RequestBody Transaction transaction)
    {
        return transactionService.insert(transaction);
    }
    @PostMapping("/insertall")
    public List<Transaction> saveall(@RequestBody List<Transaction> transaction){
    return transactionService.saveall(transaction);
    }
    @GetMapping("/fetch")
    public List<Transaction> fetch(){
        return transactionService.fetch();
    }
    @GetMapping("/fetch/{id}")
    public Transaction fetchbyid(@PathVariable Integer id){
        return transactionService.fetchbyid(id);

    }
    @PutMapping("/update/{id}")
    public Transaction update(@RequestBody Transaction transaction, @PathVariable Integer id){
        return transactionService.update(id,transaction);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Integer id){
        transactionService.delete(id);
    }

}
