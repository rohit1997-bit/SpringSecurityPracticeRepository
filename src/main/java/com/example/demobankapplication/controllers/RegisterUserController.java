package com.example.demobankapplication.controllers;


import com.example.demobankapplication.model.Customer;
import com.example.demobankapplication.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RegisterUserController {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/registerUser")
    public ResponseEntity<String> registerUser(@RequestBody Customer customer) {

        try{
              String hashPassword =  passwordEncoder.encode(customer.getPwd());
              customer.setPwd(hashPassword);
              Customer savedCustomer =customerRepository.save(customer);
              if(savedCustomer.getId() > 0){
                 return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomer.getEmail() + "saved successfully");
              }
              else {
                  return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("details not saved successfully");
              }
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
