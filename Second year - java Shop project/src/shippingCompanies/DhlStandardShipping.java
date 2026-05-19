package shippingCompanies;

import shopProducts.Product;

public class DhlStandardShipping implements StandardShipping {

	private final int dollarLimit = 100;
	private final double deliveryFeePrecent = 0.1;

	@Override
	public double standardPrice(Product product, int quantity) {

		if((product.getSelling_price()*deliveryFeePrecent*quantity) <= dollarLimit)
			return (product.getSelling_price()*deliveryFeePrecent*quantity);
		else
			return dollarLimit;
	}

}
