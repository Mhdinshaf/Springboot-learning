package edu.icet.service;

import edu.icet.model.Customer;

import java.util.List;

public interface CustomerService {
    String getName();
    public List<Customer> getCustomerList();
    public void addCustomer(Customer customer);
    void updateCustomer(Customer customer);
    void deleteCustomer(Integer id);
    Customer searchCustomer(Integer id);
}
