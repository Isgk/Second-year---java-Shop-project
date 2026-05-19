package shippingCompanies;

import FinalProject.Country;
import shopProducts.Product;

public interface ExpressShipping {

	public double expressPrice(Country destination,Product product, int quantity);

}
