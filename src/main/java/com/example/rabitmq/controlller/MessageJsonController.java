package com.example.rabitmq.controlller;


import com.example.rabitmq.Dto.User;
import com.example.rabitmq.publisher.RabbitMqProducerJson;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2")
public class MessageJsonController {

    private RabbitMqProducerJson rabbitMqProducer;

    public MessageJsonController(RabbitMqProducerJson RabbitMqProducerJson) {
        this.rabbitMqProducer = RabbitMqProducerJson;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publishMessage(@RequestBody User user) {
        rabbitMqProducer.sendJsonMessage(user);
        return ResponseEntity.ok("Message published");
    }
}
