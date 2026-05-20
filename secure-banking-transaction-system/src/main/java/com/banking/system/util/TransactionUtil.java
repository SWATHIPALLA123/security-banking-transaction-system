package com.banking.system.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionUtil {

    public static String generateTransactionReference() {

        return "TXN-"
                + System.currentTimeMillis();
    }

    public static String getCurrentDateTime() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "yyyy-MM-dd HH:mm:ss"
                );

        return LocalDateTime.now()
                .format(formatter);
    }
}