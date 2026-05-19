package shopProducts;
import java.io.Serializable;
import java.util.*;

import FinalProject.Country;
import shippingCompanies.ShippingCompany;

public class SoldThroughWebsite extends Product  implements Serializable {

	private Country detnationCountry;	
	//private Set<ShippingCompany> shipingCompany;
	private String shippingType;


	// the value will be entered when making order by customer ( the website will choose the best)
	private ShippingCompany cheapestShippingCompany;

	static Scanner scan;

	//constructor
	public SoldThroughWebsite(String productname, int costPrice, int sellingPrice, int stock,int weight) {
		super(productname, costPrice, sellingPrice, stock,weight);

		cheapestShippingCompany = null;
		this.scan= new Scanner(System.in);

	}
	// Copy constructor
	public SoldThroughWebsite(Product other , Country destinationcountry , String shippingType) {
		super(other);
		this.detnationCountry = destinationcountry;
		this.shippingType = shippingType;
		this.scan= new Scanner(System.in);
	}


	// Copy constructor
	public SoldThroughWebsite(SoldThroughWebsite other) {
		super(other);
		this.scan= new Scanner(System.in);
	}
	//public String getDestCountery() {

	//}
	public void setDestCountry(Country destCountery) {
		this.detnationCountry = new Country(destCountery);

	}
	//Defualt Companys
	//	public void setCompony(Set<ShippingCompany> Company) {
	//		shipingCompany.addAll(Company);	
	//
	//	}



	//shippingType;  0 ==> standard , 1 ==> express
	public double chooseCheapestCompany(int shippingType , Set<ShippingCompany> shipingCompaniesPointer ,int quantity) {




		Iterator<ShippingCompany> shippingCompanies = shipingCompaniesPointer.iterator();
		double lowestPrice = Double.MAX_VALUE;



		while(shippingCompanies.hasNext()) {
			ShippingCompany oneShippingCompany=shippingCompanies.next();

			//standard
			if (shippingType == 0) {
				double current_price=oneShippingCompany.standardPrice(this,quantity).standardPrice(this,quantity);
				if (current_price < lowestPrice) {
					lowestPrice = current_price;
					this.cheapestShippingCompany = oneShippingCompany;

				}
			}  
			//express
			else if (shippingType == 1) {
				double current_price=oneShippingCompany.expressPrice(this.detnationCountry,this,quantity).expressPrice(this.detnationCountry,this,quantity);
				if (current_price < lowestPrice) {
					lowestPrice = current_price;
					this.cheapestShippingCompany = oneShippingCompany;

				}
			}

		}

		return lowestPrice;
	}





	public String getShippingType() {
		return shippingType;
	}



	public void setShippingType(String shippingType) {
		this.shippingType = shippingType;
	}


}
