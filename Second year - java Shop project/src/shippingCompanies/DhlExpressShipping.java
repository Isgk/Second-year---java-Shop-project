package shippingCompanies;

import FinalProject.Country;
import shopProducts.Product;

public class DhlExpressShipping implements ExpressShipping {

	final private int delvriyFeeDollar = 100; 


	@Override
	public double expressPrice(Country destination,Product product, int quantity) {
		return delvriyFeeDollar + destination.getImportTaxDollar();
	}



}
