package FinalProject;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import shopProducts.Product;
import shopProducts.SoldInStore;

public class Invoice implements Serializable{
	final float VAT = 0.17f;
	LocalDateTime  invoiceDate ;
	Customer customer ;
	Product product;
	int quantity;
	String invoiceFormat;

	public Invoice(Customer customer ,Product product, int quantity, String invoiceFormat) {
		this.invoiceDate = LocalDateTime.now();
		this.customer = customer;
		this.product = product;
		this.quantity = quantity;
		this.invoiceFormat = invoiceFormat;
	}

	//copy contructor
	public Invoice(Invoice other) {
		this.invoiceDate = other.invoiceDate;
		this.customer = new Customer(other.customer);
		this.product = new SoldInStore(product);
		this.quantity = other.quantity;

	}



	public double calcSum(double productValue, double deliveryValue) {

		return (productValue+deliveryValue);
	}


	public void printInvoice() {
		if (this.invoiceFormat.equals("Customer")) {
			formatForCustomer();
		}else if (this.invoiceFormat.equals("Accountant")) {
			formatForAccountant();
		}
	}


	private void formatForCustomer() {
		System.out.println("Current date and time: "+ this.invoiceDate +"\n"+ this.customer.toString());
		System.out.println("product name : " + this.product.getProductname());
		System.out.println("one product selling price before VAT : " + this.product.getSelling_price());
		System.out.println("quantity : " + this.quantity);
		System.out.println("products selling before VAT : " + this.product.getSelling_price()*this.quantity);
		System.out.println("VAT : " + VAT);
		double final_price = this.product.getSelling_price()* (1+VAT) * this.quantity;
		System.out.println("products selling price after VAT : " + final_price + "$, " + PriceConvertor.dollarlToShekel(final_price) + "NIS" );
	}

	private void formatForAccountant() {
		System.out.println("Current date and time: "+ this.invoiceDate + this.customer.toString());
		System.out.println("product name : " + this.product.getProductname());
		System.out.println("one product cosr price : "+ this.product.getCostPrice());
		System.out.println("one product selling price : " + this.product.getSelling_price());
		System.out.println("quantity : " + this.quantity);
		double total_profit =  (this.product.getSelling_price() - this.product.getCostPrice()) *this.quantity;
		System.out.println("total profits : " + total_profit + "$, " + PriceConvertor.dollarlToShekel(total_profit));
	}



}
