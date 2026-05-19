package shippingCompanies;

import java.io.Serializable;

import FinalProject.Country;
import shopProducts.Product;

public abstract class ShippingCompany implements Serializable{

	
	private String contact;
	private String contactWhatsappNumber;

	// constructor
	public ShippingCompany(String contact, String contactWhatsappNumber) {
		
		this.contact = contact;
		this.contactWhatsappNumber = contactWhatsappNumber;
	}

	// Copy constructor
	public ShippingCompany(ShippingCompany other) {
		
		this.contact = other.getContact();
		this.contactWhatsappNumber = other.getContactWhatsappNumber();
	}


	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getContactWhatsappNumber() {
		return contactWhatsappNumber;
	}

	public void setContactWhatsappNumber(String contactWhatsappNumber) {
		this.contactWhatsappNumber = contactWhatsappNumber;
	}
	
	public abstract ExpressShipping expressPrice(Country destination,Product product, int quantity);
	public abstract StandardShipping standardPrice(Product product, int quantity);

}
