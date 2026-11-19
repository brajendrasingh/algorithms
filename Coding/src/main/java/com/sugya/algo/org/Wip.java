package com.sugya.algo.org;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Wip {
    public void groupByTransactionType() {
        List<Transaction> transactions = List.of(
                new Transaction(1, TransactionType.DEBIT, 1000),
                new Transaction(2, TransactionType.CREDIT, 500),
                new Transaction(3, TransactionType.DEBIT, 250),
                new Transaction(4, TransactionType.CREDIT, 700)
        );
        Map<TransactionType, List<Transaction>> res = transactions.stream().collect(Collectors.groupingBy(t -> t.type()));
        res.forEach((k, v) -> System.out.println(k + " => " + v));
    }
}

enum TransactionType {
    DEBIT, CREDIT
}

record Transaction(long id, TransactionType type, double amount) {
}