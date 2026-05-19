package shopProducts;

import java.io.Serializable;
import java.util.*;

import FinalProject.Order;
import FinalProject.PriceConvertor;
import FinalProject.ShopData;

public class Product implements Serializable {

	private String productname;
	private double costPrice;
	private double sellingPrice;
	private double ProductWeight;
	private  int stock;
	private List<Order> orders;

	//constructor 
	public Product(String productname, double costPrice, double selling_price, int stock, double weight) {
		this.productname = productname;
		this.costPrice = costPrice;
		this.sellingPrice = selling_price;
		this.stock = stock;
		this.ProductWeight = weight;
		orders = new ArrayList<Order>();
	}
	//Copy  constructor 
	public Product(String productname) {
		this.productname = productname;	
	}

	//Copy  constructor 
	public Product(Product other) {
		this.productname = other.getProductname();
		this.costPrice = other.getCostPrice();
		this.sellingPrice = other.getSelling_price();
		this.stock = other.getStock();
		this.ProductWeight = other.getProductWeight();
		orders = new ArrayList<Order>();
	}

	public double getProductWeight() {
		return ProductWeight;
	}

	public void setProductWeight(double productWeight) {
		ProductWeight = productWeight;
	}

	public String getProductname() {
		return productname;
	}

	public void setProductname(String productname) {
		this.productname = productname;
	}

	public double getCostPrice() {
		return costPrice;
	}

	public void setCostPrice(double costPrice) {
		this.costPrice = costPrice;
	}

	public double getSelling_price() {
		return sellingPrice;
	}

	public void setSelling_price(double selling_price) {
		this.sellingPrice = selling_price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public List<Order> getOrders() {
		return orders;
	}

	public void setOrders(List<Order> orders) {
		orders = orders;
	}

	@Override
	public String toString() {
		String returnedString = "Product [product name=" + productname + ", cost Price=" + costPrice + ", selling price=" + sellingPrice
				+ ", stock=" + stock + " Product Weight=" + ProductWeight + "]";

		return returnedString;

	}

	public void specificPrint() {
		ShopData shop_data = ShopData.getInstance();
		String productType = "";
		int TotalSellingCounter = 0;
		if (this instanceof SoldInStore) productType = "Sold In Store";
		else if (this instanceof SoldThroughWebsite) productType = "Sold Through WebSite";
		else productType = "Sold To Whole Salers";

		String product_info = " product name = " + this.productname + " , product Type = " + productType + ", stock = " + this.stock  ;
		System.out.println(product_info);


		if (this instanceof SoldInStore) {
			int invoice_counter = 1;
			for (Order o : this.orders) {
				TotalSellingCounter += o.getQuantity();
				System.out.println("\ninvoice " + invoice_counter++);
				o.getOrderInvoice().printInvoice();

			}
		}else if (this instanceof SoldThroughWebsite) {
			int order_counter = 1;
			for (Order o : this.orders) {
				System.out.println("\norder " + order_counter++);
				TotalSellingCounter += o.getQuantity();
				String shippingType = ((SoldThroughWebsite) o.getOrderProduct()).getShippingType();
				System.out.println("\nshipment type = " + shippingType);
				int shipping_type = shippingType == "standard" ? 0 : 1;
				double cheapest_shippingCost = ((SoldThroughWebsite) o.getOrderProduct()).chooseCheapestCompany(shipping_type, shop_data.getShipingCompanies(), o.getQuantity());
				System.out.println("\nshipping cost = " + cheapest_shippingCost + "$, " + PriceConvertor.dollarlToShekel(cheapest_shippingCost) + " NIS");
			}
		} else if (this instanceof SoldToWholesalers) {
			for (Order o : this.orders) {
				TotalSellingCounter += o.getQuantity();
			}
		}

		
		double total_profit = TotalSellingCounter * (this.getSelling_price() - this.getCostPrice());

		String tolal_selling = " total selling counter = " + TotalSellingCounter + " , total profit = " + total_profit + "$, " + PriceConvertor.dollarlToShekel(total_profit)+ "NIS";
		System.out.println(tolal_selling);


	}

	public void printOrderProfit() {
		ShopData shop_data = ShopData.getInstance();
		String productType = "";
		int TotalSellingCounter = 0;
		if (this instanceof SoldInStore) productType = "Sold In Store";
		else if (this instanceof SoldThroughWebsite) productType = "Sold Through WebSite";
		else productType = "Sold To Whole Salers";

		String product_info = " product name = " + this.productname + " , product Type = " + productType + ", stock = " + this.stock  ;
		System.out.println(product_info);


		int order_counter = 1;
		for (Order o : this.orders) {
			TotalSellingCounter += o.getQuantity();
			System.out.println(o.toString());
			System.out.println("***********************************");
			double order_profit = o.getQuantity() *(this.getSelling_price()- this.getCostPrice());
			System.out.println("order's profit = " + order_profit + "$, " + PriceConvertor.dollarlToShekel(order_profit)+ "NIS");
			System.out.println("***********************************");				

		}

		System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");	
		double total_profit = TotalSellingCounter * (this.getSelling_price() - this.getCostPrice());
		String tolal_selling = " total selling counter = " + TotalSellingCounter + " , total profit = " + total_profit + "$, " + PriceConvertor.dollarlToShekel(total_profit) + "NIS";

		System.out.println(tolal_selling);
		System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");


	}

	public String shortcutPrint() {
		String returnedString = "product name : " + productname + " , stock : " + stock ;
		return returnedString;
	}



	public void setProductInfo() {
		Scanner scn = new Scanner(System.in);
		System.out.println("How Much The Product Cost Price In Shekel :");
		this.costPrice =scn.nextDouble();
		scn.nextLine();
		System.out.println("How Much The Product Selling Price In Shekel :");
		this.sellingPrice =scn.nextDouble();
		scn.nextLine();
		System.out.println("How Many Products avilable in Stock:");
		this.stock =scn.nextInt();
		scn.nextLine();
		System.out.println("What is the Product Weight:");
		this.ProductWeight =scn.nextDouble();
		scn.nextLine();
	}



}
