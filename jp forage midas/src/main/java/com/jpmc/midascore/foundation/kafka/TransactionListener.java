package com.jpmc.midascore.foundation.kafka;

import com.jpmc.midascore.foundation.Transaction;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransactionListener {

    @KafkaListener(
        topics = "${midas.kafka.topic}",
        groupId = "midas-core-group", // groupId may be changed as needed
        containerFactory = "kafkaListenerContainerFactory"
    )
    public void listen(Transaction transaction) {
        // Handle the incoming transaction here
        // For now, simply log for debugging/testing
        System.out.println("Received transaction: " + transaction);
    }
}
