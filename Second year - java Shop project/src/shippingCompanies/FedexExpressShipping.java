package shippingCompanies;

import FinalProject.Country;
import shopProducts.Product;

public class FedexExpressShipping implements ExpressShipping {
	private final int expressFeeDollar = 50 ;
	private final int weightRaioPerFee = 10 ;

	@Override
	public double expressPrice(Country destination,Product product, int quantity) {
		return ( destination.getImportTaxDollar() + ((product.getProductWeight()*quantity/weightRaioPerFee)*expressFeeDollar) ) ;
	}



}
