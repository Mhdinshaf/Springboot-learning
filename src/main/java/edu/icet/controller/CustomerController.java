package edu.icet.controller;


import edu.icet.model.Customer;
import edu.icet.service.CustomerService;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customer")
public class CustomerController {

    final CustomerService customerService;

    @GetMapping("/get")
    public List<Customer> getAllobj(){
        return customerService.getCustomerList();
    }

    @PostMapping("/Add")
    public void addCustomerobj(@RequestBody Customer customer){
        customerService.addCustomer(customer);
    }

    @PostMapping("/Update")
    public void updateCustomerobj(@RequestBody Customer customer){
        customerService.updateCustomer(customer);
    }
    @DeleteMapping("/Delete-by-id/{id}")
    public void deleteCustomerobj(@PathVariable Integer id){
        customerService.deleteCustomer(id);
    }

    @GetMapping("/Search-by-id/{id}")
    public  Customer getSearchobj(@PathVariable Integer id){
       return   customerService.searchCustomer(id);
    }


}
