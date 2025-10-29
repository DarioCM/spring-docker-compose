package dev.dario.compose;

import org.springframework.boot.SpringApplication;

public class TestSpringDockerComposeApplication {

  public static void main(String[] args) {
    SpringApplication.from(SpringDockerComposeApplication::main)
        .with(TestcontainersConfiguration.class).run(args);
  }

}
