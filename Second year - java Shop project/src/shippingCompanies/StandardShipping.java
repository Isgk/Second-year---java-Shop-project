package shippingCompanies;

import shopProducts.Product;

public interface StandardShipping {

	double standardPrice(Product product, int quantity);

}
