package com.example.clbankworker.TransactionHistoricExport;

import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.stereotype.Service;

@Service
public class ClBankWorkerService {

    @SqsListener("myQueue")
    private void message(String message) {
        System.out.println(message);
    }
}
