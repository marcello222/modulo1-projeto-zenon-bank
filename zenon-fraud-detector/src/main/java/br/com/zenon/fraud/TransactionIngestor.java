package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class TransactionIngestor {

    private static final int HEADER_LINES = 1;
    private static final int MAX_TRANSACTIONS = 1_000;

    public List<Transaction> ingest(String fileName) throws IOException {
        try (Stream<String> lines = Files.lines(Path.of(fileName))) {
            return lines
                    .skip(HEADER_LINES)
                    .limit(MAX_TRANSACTIONS)
                    .map(this::parse)
                    .toList();
        }
    }

    private Transaction parse(String line) {
        String[] columns = line.split(",");

        return new Transaction(
                Integer.parseInt(columns[0]),
                TransactionType.valueOf(columns[1]),
                new BigDecimal(columns[2]),
                new TransactionCustomer(columns[3], new BigDecimal(columns[4]), new BigDecimal(columns[5])),
                new TransactionCustomer(columns[6], new BigDecimal(columns[7]), new BigDecimal(columns[8])),
                "1".equals(columns[9]),
                "1".equals(columns[10])
        );
    }
}
