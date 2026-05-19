package shippingCompanies;

import java.io.Serializable;

import FinalProject.Country;
import shopProducts.Product;

public class DhlCompany extends ShippingCompany  implements Serializable{


	//Constructor
	public DhlCompany(String contact, String contactWhatsappNumber) {
		super(contact, contactWhatsappNumber);	
	}

	public DhlCompany(DhlCompany other) {
		super(other.getContact(), other.getContactWhatsappNumber());
	}

	@Override
	public ExpressShipping expressPrice(Country destination,Product product, int quantity) {	
		return new DhlExpressShipping();
	}

	@Override
	public StandardShipping standardPrice(Product product, int quantity) {
		return new DhlStandardShipping();
	}


}
