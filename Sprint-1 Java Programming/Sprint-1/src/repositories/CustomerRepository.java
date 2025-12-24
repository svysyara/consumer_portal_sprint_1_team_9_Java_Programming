package repositories;

import models.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {
    private final List<Customer> database = new ArrayList<>();

    public Customer save(Customer customer) {
    	database.add(customer);
        return customer;
    }

	public Customer findByEmail(String email) {
        for (Customer c : database) {
            if (c.getEmail() != null && c.getEmail().equalsIgnoreCase(email)) {
                return c;
            }
        }
        return null;
    }

    public Customer findByCustomerID(Integer customerID) {
        for (Customer c : database) {
            if (c.getCustomerID() != null && c.getCustomerID().equals(customerID)) {
                return c;
            }
        }
        return null;
    }

    public List<Customer> findAll() {
        return new ArrayList<>(database);
    }
}
