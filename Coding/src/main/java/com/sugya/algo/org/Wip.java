package com.sugya.algo.org;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Wip {
    public void groupByTransactionType() {
        List<Transaction> transactions = List.of(
                new Transaction(1, TransactionType.DEBIT, 1000, LocalDate.of(2026, 11, 25)),
                new Transaction(2, TransactionType.CREDIT, 500, LocalDate.of(2026, 11, 25)),
                new Transaction(3, TransactionType.DEBIT, 250, LocalDate.of(2026, 11, 25)),
                new Transaction(4, TransactionType.CREDIT, 700, LocalDate.of(2026, 11, 25))
        );
        Map<TransactionType, List<Transaction>> res = transactions.stream().collect(Collectors.groupingBy(t -> t.type()));
        res.forEach((k, v) -> System.out.println(k + " => " + v));
    }

    public void groupByDateAndSum() {
        List<Transaction> transactions = List.of(
                new Transaction(1, TransactionType.DEBIT, 1000, LocalDate.of(2026, 11, 25)),
                new Transaction(2, TransactionType.CREDIT, 500, LocalDate.of(2026, 11, 25)),
                new Transaction(3, TransactionType.DEBIT, 250, LocalDate.of(2026, 11, 26)),
                new Transaction(4, TransactionType.CREDIT, 700, LocalDate.of(2026, 11, 27)));

        // Group by date and sum the amounts
        Map<LocalDate, Double> sumByDate = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::date, Collectors.summingDouble(Transaction::amount)));

        sumByDate.forEach((date, total) -> System.out.println(date + " -> " + total));
    }

}

enum TransactionType {
    DEBIT, CREDIT
}

record Transaction(long id, TransactionType type, double amount, LocalDate date) {
}