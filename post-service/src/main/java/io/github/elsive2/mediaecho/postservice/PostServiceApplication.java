package io.github.elsive2.mediaecho.postservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PostServiceApplication {

    // todo: fix warnings on startup
    public static void main(String[] args) {
        SpringApplication.run(PostServiceApplication.class, args);
    }

}
