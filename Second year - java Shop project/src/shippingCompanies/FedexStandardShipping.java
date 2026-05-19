package shippingCompanies;

import shopProducts.Product;

public class FedexStandardShipping implements StandardShipping {

	private final int standardFeeDollar = 10 ;
	private final int weightRaioPerFee = 10 ;

	@Override
	public double standardPrice(Product product, int quantity) {
		return (product.getProductWeight()*quantity/10)*standardFeeDollar;
	}

}
