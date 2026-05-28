package io.github.elsive2.mediaecho.feedworker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class FeedWorkerApplication {

    public static void main(String[] args) {
        SpringApplication.run(FeedWorkerApplication.class, args);
    }

}
