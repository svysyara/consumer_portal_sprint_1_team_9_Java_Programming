import java.util.List;

import models.Customer;
import services.CustomerService;
import services.PolicyService;
import util.UserInput;

public class Main {
	public static void main(String[] args) throws InterruptedException {
		seedDemoData();
		System.out.println("""
				***************************************
				Welcome to Customer Management System
				***************************************""");

		int choice;

		do {
			Thread.sleep(1000);
			System.out.println("""

					Please choose an option:
					[1] Policy Listing
					[2] Customer Registration
					[3] Search Customer by Email
					[4] Customer by CustomerId
					[5] View Customers by Email Domain
					[6] Exit
					""");

			choice = UserInput.takeInteger("Enter your choice: ");
			System.out.println();

			switch (choice) {
			case 1 -> {
				System.out.println("You have selected the Policy Listing Feature.\n");
				for (String policy: PolicyService.getPolicyListingForAdmin()) {
					System.out.println(policy);
				}
			}

			case 2 -> {
				System.out.println("You have selected the Customer Registration Feature.\n");
				
		        Integer customerID = UserInput.getConsumerID();
		        System.out.println("Generated Customer ID (default): " + customerID);

		        String customerName = UserInput.takeStringWithMax("Customer Name (max 50): ", 50);

		        String email = UserInput.takeEmail("Email: ");

		        String password = UserInput.takePassword("Password (at least 8 char with [a-zA-Z0-9#@]: ");

		        String address = UserInput.takeStringWithMax("Address (max 100): ", 100);

		        String phone = UserInput.takePhoneNumber("Phone: ");

		        String nomineeName = UserInput.takeString("Nominee Name: ");

		        String relationship = UserInput.takeString("Relationship with Customer: ");

		        Customer customer = new Customer(
		                customerID, customerName, email, password,
		                address, phone, nomineeName, relationship
		        );

		        Customer saved = CustomerService.addCustomer(customer);

		        System.out.println("Customer Registration is successful");
		        System.out.println("Registered Customer ID: " + saved.getCustomerID());
			}

			case 3 -> {
				System.out.println("You have selected the Search Customer Feature.\n");
				
				String email = UserInput.takeEmail("Enter email to search: ");
				Customer customer = CustomerService.getCustomerByEmail(email);
				
				System.out.println();
				
				if (customer == null) System.out.println("No customer found with eamil: " + email);
				else System.out.println(customer);
			}

			case 4 -> {
				System.out.println("You have selected the Search Customer Feature.\n");
				
				Integer customerID = UserInput.takeInteger("Enter customer ID to search: ");
				Customer customer = CustomerService.getCustomerByCustomerID(customerID);
				
				System.out.println();
				
				if (customer == null) System.out.println("No customer found with ID: " + customerID);
				else System.out.println(customer + "\n");
			}

			case 5 -> {
				System.out.println("You have selected the View Customers by Email Domain Feature. \n");
				
				String domain = UserInput.takeString("Enter domain to search: ");
				List<Customer> customers = CustomerService.getCustomerByDomain(domain);
				
				System.out.println();
				
				if (customers.isEmpty()) System.out.println("No customer found with domain: " + domain);
				else for (Customer customer: customers) System.out.println(customer + "\n");
			}

			case 6 -> System.out.println("""
					***************************************
					Good Bye Administrator!!
					***************************************
					""");

			default -> System.out.println("“You have selected an inappropriate option. Kindly select an appropriate option.");

			}

		} while (choice != 6);

	}

	private static void seedDemoData() {
		Customer c1 = new Customer(UserInput.getConsumerID(), "Anita", "anita@gmail.com", "P@ssw0rd1", "Bangalore",
				"9876543210", "Vijay", "Spouse");
		CustomerService.addCustomer(c1);

		Customer c2 = new Customer(UserInput.getConsumerID(), "Bala", "bala@yahoo.com", "P@ssw0rd2", "Chennai",
				"9876543211", "Lakshmi", "Parent");
		CustomerService.addCustomer(c2);

		Customer c3 = new Customer(UserInput.getConsumerID(), "Challa Reddy", "challa.reddy@gmail.com", "P@ssw0rd3",
				"Bangalore", "9876543212", "Reddy", "Sibling");
		CustomerService.addCustomer(c3);

		Customer c4 = new Customer(UserInput.getConsumerID(), "Divya", "divya@hotmail.com", "P@ssw0rd4", "Hyderabad",
				"9876543213", "Rahul", "Spouse");
		CustomerService.addCustomer(c4);
	}
}
