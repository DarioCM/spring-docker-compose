package dev.dario.compose;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/greetings")
public class GreetingsController {

  @GetMapping
  public ResponseEntity getGreetings(){
    return ResponseEntity.ok().body("GREETINGS FROM KUBERNETES!!!");
  }



}
