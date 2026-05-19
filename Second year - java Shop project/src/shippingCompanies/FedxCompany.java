package shippingCompanies;

import java.io.Serializable;

import FinalProject.Country;
import shopProducts.Product;

public class FedxCompany extends ShippingCompany  implements Serializable {

	//constructor
	public FedxCompany(String contact, String contactWhatsappNumber) {
		super(contact, contactWhatsappNumber);	
	}

	public FedxCompany(FedxCompany other) {
		super(other.getContact(), other.getContactWhatsappNumber());
	}

	@Override
	public ExpressShipping expressPrice(Country destination,Product product, int quantity) {	
		return new FedexExpressShipping();
	}

	@Override
	public StandardShipping standardPrice(Product product, int quantity) {
		return new FedexStandardShipping();
	}

}
