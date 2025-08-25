package com.crud.exercice.controller;


import com.crud.exercice.entities.Customer;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/customers/")
public class CustomerController {

    private List<Customer> list = new ArrayList<>();

    public CustomerController() {

        Customer c = new Customer();
        c.setId(1);
        c.setFirstName("Hector");
        c.setLastName("Perez");
        c.setEmail("perez@gmail.com");
        c.setAddress("Rio Cuarto");
        list.add(c);

        Customer c2 = new Customer();
        c2.setId(2);
        c2.setFirstName("Prueva");
        c2.setLastName("Perez");
        c2.setEmail("prueva@gmail.com");
        c2.setAddress("Rio4");
        list.add(c2);
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable Integer id) {
        // using STREAM
        return list.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
//      for (Customer  customer: list) {
//          if(customer.getId().equals(id)){
//              return customer;
//          }
//      }
//        return null;
    }

    @GetMapping("/customer")
    public List<Customer> getAllCustomer() {
        return list;
    }

    @PostMapping("/customer")
    public ResponseEntity<String> addCustomer(@RequestBody @Valid Customer customer) {
        list.add(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body("Cliente creado exitosamente");
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Integer id) {
        boolean removed = list.removeIf(customer -> customer.getId().equals(id));
        return removed ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }


//    @PutMapping("/customer")
//    public void updateCustomer(){
//
//    }
//
//    @PutMapping("/customer")
//    public List<Customer> searchCustomer(){
//        return null;
//    }}

}