package com.example.expence_tracker.service;

import com.example.expence_tracker.entity.Transaction;
import com.example.expence_tracker.repository.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepo transactionRepo;
    public Transaction insert(Transaction transaction) {
        return  transactionRepo.save(transaction);
    }

    public List<Transaction> saveall(List<Transaction> transaction) {
        return transactionRepo.saveAll(transaction);
    }

    public List<Transaction> fetch() {
        return transactionRepo.findAll();
    }

    public Transaction fetchbyid(Integer id) {
        return transactionRepo.findById(id).orElse(null);
    }

    public Transaction update(Integer id, Transaction transaction) {
        Transaction existingTransaction=transactionRepo.findById(id).orElse(null);
        if(existingTransaction!=null){
            existingTransaction.setAmount(transaction.getAmount());
            existingTransaction.setUser(transaction.getUser());
            existingTransaction.setCategory(transaction.getCategory());
            existingTransaction.setDescription(transaction.getDescription());
            return transactionRepo.save(existingTransaction);
        }
        return null;
    }

    public void delete(Integer id) {
        transactionRepo.deleteById(id);
    }
}
