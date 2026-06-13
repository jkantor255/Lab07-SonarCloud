package pk.kj.pasir_kantor_jolanta.service;


import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import pk.kj.pasir_kantor_jolanta.dto.TransactionDTO;
import pk.kj.pasir_kantor_jolanta.model.Debt;
import pk.kj.pasir_kantor_jolanta.model.Transaction;
import pk.kj.pasir_kantor_jolanta.dto.BalanceDTO;
import pk.kj.pasir_kantor_jolanta.model.User;
import pk.kj.pasir_kantor_jolanta.repository.DebtRepository;
import pk.kj.pasir_kantor_jolanta.repository.TransactionRepository;
import pk.kj.pasir_kantor_jolanta.repository.UserRepository;
import pk.kj.passir_kantor_jolanta.model.TransactionType;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final DebtRepository debtRepository;


    public TransactionService(TransactionRepository transactionRepository, UserRepository userRepository, DebtRepository debtRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.debtRepository = debtRepository;
    }

    public User getCurrentUser() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getName() == null) {
            throw new AccessDeniedException("Użytkownik nie jest uwierzytelniony");
        }
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(()->new EntityNotFoundException("Nie znaleziono zalogowanego użytkownika:" + email));
    }

    public List<Transaction> getAllTransactions() {
        //return transactionRepository.findAll();
        User user = getCurrentUser();
        return transactionRepository.findAllByUser(user);
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nie znaleziono transakcji o ID " + id));
    }

    public Transaction updateTransaction(Long id, TransactionDTO transactionDTO) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nie znaleziono transakcji o ID " + id));

        if (!transaction.getUser().getEmail().equals(getCurrentUser().getEmail())) {
            throw new AccessDeniedException("Nie masz dostępu do tej transakcji");
        }

        transaction.setAmount(transactionDTO.getAmount());
        transaction.setType(transactionDTO.getType());
        transaction.setTags(transactionDTO.getTags());
        transaction.setNotes(transactionDTO.getNotes());
        return transactionRepository.save(transaction);

    }

    //Zadanie samodzielne
    public Transaction createTransaction(TransactionDTO transactionDTO) {
        Transaction transaction = new Transaction();

        transaction.setAmount(transactionDTO.getAmount());
        transaction.setType(transactionDTO.getType());
        transaction.setTags(transactionDTO.getTags());
        transaction.setNotes(transactionDTO.getNotes());
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setUser(getCurrentUser());
        transaction.setTimestamp(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }

    public Transaction deleteTransaction(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nie znaleziono transakcji o ID " + id));

        transactionRepository.delete(transaction);
        return transaction;
    }


//Lab04 - zadanie samodzielne
public BalanceDTO getUserBalance(User user, Float days) {
    List<Transaction> userTransactions = transactionRepository.findByUser(user);

//zadanie samodzielne
    if (days != null) {
        long secondsToSubtract = (long) (days * 24 * 60 * 60);
        LocalDateTime sinceDate = LocalDateTime.now().minusSeconds(secondsToSubtract);
        userTransactions = transactionRepository.findAllByUserAndTimestampGreaterThanEqual(user, sinceDate);
    } else {
        userTransactions = transactionRepository.findByUser(user);
    }
  ///

    double debt = debtRepository.findByCreditorId(user.getId()).stream()
            .filter(d -> !d.isPaidByDebtor() && !d.isConfirmedByCreditor()) // uwzględniamy tylko długi, które nie zostały jeszcze spłacone ani potwierdzone
            .mapToDouble(Debt::getAmount)
            .sum();

    double income = userTransactions.stream()
            .filter(t -> t.getType() == TransactionType.INCOME)
            .mapToDouble(Transaction::getAmount)
            .sum();

    double expense = userTransactions.stream()
            .filter(t -> t.getType() == TransactionType.EXPENSE)
            .mapToDouble(Transaction::getAmount)
            .sum()+ debt; //dodanie do wydatków długów, które użytkownik musi spłacić

    double balance = income - expense;

    return new BalanceDTO(income, expense, balance);
}


}