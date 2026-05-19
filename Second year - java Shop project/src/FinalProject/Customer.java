package FinalProject;
import java.io.Serializable;
import java.util.*;

public class Customer implements Serializable{

	private String customerName ;
	private String mobile;

	//constructor
	public Customer(String customerName, String mobile) {
		this.customerName = customerName;
		this.mobile = mobile;
	}

	//Copy constructor
	public Customer(Customer other) {
		this.customerName = other.getCustomerName();
		this.mobile = other.getMobile();
	}

	//Getters and Setters
	public String getCustomerName() {
		return this.customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getMobile() {
		return this.mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	@Override
	public String toString() {
		return "Customer [customerName=" + customerName + ", mobile=" + mobile + "]";
	}










}
