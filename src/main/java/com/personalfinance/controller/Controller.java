package com.personalfinance.controller;

import com.personalfinance.dto.RegisterRequest;
import com.personalfinance.dto.userCreation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class Controller {

    @GetMapping("/getName")
    public ResponseEntity<String> getName( @Valid @RequestBody RegisterRequest registerRequest){
    return new ResponseEntity<>("Pru",HttpStatus.OK);

    }

    @PostMapping("/userCreation")
    public ResponseEntity<String> userCreation(@Valid @RequestBody userCreation user){
        return ResponseEntity.ok("prudhvi");
    }
}
