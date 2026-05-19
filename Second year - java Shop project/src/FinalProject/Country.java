package FinalProject;

import java.io.Serializable;

public class Country  implements Serializable {

	private String countryName;
	private int importTaxDollar;
	final private int defualtTax = 20;

	//constructor
	public Country(String countryName) {
		super();
		this.countryName = countryName;
		this.importTaxDollar = defualtTax;
	}

	//constructor
	public Country(String countryName, int importTaxDollar) {
		super();
		this.countryName = countryName;
		this.importTaxDollar = importTaxDollar;
	}

	//Copy constructor
	public Country(Country other) {
		super();
		this.countryName = other.getCountryName();
		this.importTaxDollar = other.getImportTaxDollar();
	}

	//Getters and Setters - Start
	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public int getImportTaxDollar() {
		return importTaxDollar;
	}

	public void setImportTaxDollar(int importTaxDollar) {
		this.importTaxDollar = importTaxDollar;
	}
	//Getters and Setters - End

	@Override
	public String toString() {
		return "countryName";
	}


}
