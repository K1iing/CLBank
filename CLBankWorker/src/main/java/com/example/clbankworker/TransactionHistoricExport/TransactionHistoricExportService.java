package com.example.clbankworker.TransactionHistoricExport;

import io.awspring.cloud.sqs.annotation.SqsListener;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TransactionHistoricExportService {

    private final SqsTemplate sqsTemplate;

    @SqsListener("myQueue")
    public void message (String message) {
        System.out.println(message);
    }
}
