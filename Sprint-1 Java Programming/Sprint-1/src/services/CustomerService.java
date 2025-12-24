package services;

import models.Customer;
import repositories.CustomerRepository;

import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    private static final CustomerRepository repository = new CustomerRepository();

    public static Customer addCustomer(Customer customer) {
        return repository.save(customer);
    }

    public static Customer getCustomerByEmail(String email) {
        return repository.findByEmail(email);
    }

    public static Customer getCustomerByCustomerID(Integer customerID) {
        return repository.findByCustomerID(customerID);
    }

	public static List<Customer> getCustomerByDomain(String domain) {
        List<Customer> result = new ArrayList<>();
        for (Customer c : repository.findAll()) {
            if (c.getEmail() != null && c.getEmail().toLowerCase().endsWith("@" + domain.toLowerCase())) {
                result.add(c);
            }
        }
        return result;
    }

    public static List<Customer> getAllCustomers() {
        return repository.findAll();
    }
}