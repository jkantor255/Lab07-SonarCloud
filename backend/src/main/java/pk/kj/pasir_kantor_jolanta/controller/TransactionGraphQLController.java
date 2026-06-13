package pk.kj.pasir_kantor_jolanta.controller;

import jakarta.validation.Valid;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import pk.kj.pasir_kantor_jolanta.dto.BalanceDTO;
import pk.kj.pasir_kantor_jolanta.dto.TransactionDTO;
import pk.kj.pasir_kantor_jolanta.model.Transaction;
import pk.kj.pasir_kantor_jolanta.model.User;
import pk.kj.pasir_kantor_jolanta.service.TransactionService;

import java.util.List;

@Controller
public class TransactionGraphQLController {
    private final TransactionService transactionService;

    public TransactionGraphQLController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @QueryMapping
    public List<Transaction> transactions() {

        return transactionService.getAllTransactions();
    }

    @MutationMapping
    public Transaction addTransaction(
            @Valid @Argument TransactionDTO transactionDTO) {
        return transactionService.createTransaction(transactionDTO);
    }

    @MutationMapping
    public Transaction updateTransaction(
            @Argument Long id,
            @Valid @Argument TransactionDTO transactionDTO) {
        return transactionService.updateTransaction(id, transactionDTO);
    }

    @MutationMapping
    public Boolean deleteTransaction(@Argument Long id) {
        transactionService.deleteTransaction(id);
        return true;
    }

    @QueryMapping
    public BalanceDTO userBalance(@Argument() Float days) {
        User user = transactionService.getCurrentUser();
        return transactionService.getUserBalance(user, days);
    }


    /// /OLD VERSION:
//    public BalanceDTO userBalance() {
//        User user = transactionService.getCurrentUser();
//        return transactionService.getUserBalance(user, 3f);
//    }

}

