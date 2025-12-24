package models;

public class Customer {
	private Integer customerID;
	private String customerName;
	private String email;
	private String password;
	private String address;
	private String phone;
	private String nomineeName;
	private String relationship;

	public Customer() {
	}

	public Customer(Integer customerID, String customerName, String email, String password, String address,
			String phone, String nomineeName, String relationship) {
		this.customerID = customerID;
		this.customerName = customerName;
		this.email = email;
		this.password = password;
		this.address = address;
		this.phone = phone;
		this.nomineeName = nomineeName;
		this.relationship = relationship;
	}

	public Integer getCustomerID() {
		return customerID;
	}

	public void setCustomerID(Integer customerID) {
		this.customerID = customerID;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getNomineeName() {
		return nomineeName;
	}

	public void setNomineeName(String nomineeName) {
		this.nomineeName = nomineeName;
	}

	public String getRelationship() {
		return relationship;
	}

	public void setRelationship(String relationship) {
		this.relationship = relationship;
	}

	@Override
	public String toString() {
		return "Customer Details:\n" + "Customer ID: " + customerID + "\n" + "Customer Name: " + customerName + "\n"
				+ "Email: " + email + "\n" + "Password: " + password + "\n" + "Address: " + address + "\n" + "Phone: "
				+ phone + "\n" + "Nominee Name: " + nomineeName + "\n" + "Relationship: " + relationship;
	}
}
