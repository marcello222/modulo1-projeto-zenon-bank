package br.com.zenon;

import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionIngestor;

import java.io.IOException;
import java.util.List;

public class Main {

    private static final String PAYSIM_FILE = "data/PS_20174392719_1491204439457_log.csv";

    public static void main(String[] args) throws IOException {
        List<Transaction> transactions = new TransactionIngestor().ingest(PAYSIM_FILE);

        transactions.stream()
                .limit(10)
                .forEach(System.out::println);
    }
}
