package FinalProject;

import java.awt.datatransfer.SystemFlavorMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import java.util.Map.Entry;

import javax.print.attribute.standard.MediaSize.Other;

import shippingCompanies.DhlCompany;
import shippingCompanies.FedxCompany;
import shippingCompanies.ShippingCompany;
import shopProducts.Product;
import shopProducts.SoldInStore;
import shopProducts.SoldThroughWebsite;
import shopProducts.SoldToWholesalers;

public class StoreMenue extends MenuTemplate {


	@Override
	void printMenu() {
		System.out.println("######################################################## ");
		System.out.println("Welcome to the store: ");
		System.out.println("######################################################## ");
		System.out.println("4.1)For loading Store Data 	,Enter - A/a");
		System.out.println("4.2)For Sorting products according Makat    ,Enter - B/b");
		System.out.println("4.3)For removing product   ,Enter - C/c");
		System.out.println("4.4)For update stock   ,Enter - D/d");
		System.out.println("4.5)For make new order   ,Enter - F/f");
		System.out.println("4.6)For removing oreders   ,Enter - G/g");
		System.out.println("4.7)For search by product's makat   ,Enter - H/h");
		System.out.println("4.8)For print all products with orders  ,Enter - I/i");
		System.out.println("4.9)For print product's order profit  ,Enter - J/j");
		System.out.println("4.10)For make/restore backup of total system   ,Enter - K");
		System.out.println("4.11)For Exit,Enter - E");
		System.out.println("########################################################\n");
		System.out.println("Please Enter Your Selection: ");	
	}

	@Override
	String takeInputsMenu() {	
		userInputChar = inputManger.getUserString("Selection").toUpperCase();
		return userInputChar;
	}

	@Override
	void goodBye() {
		System.out.println("Bye Bye , Thanks For visiting our Store.");	
	}

	@Override
	void makeSelection(String sel) {

		ShopData existedShopData = ShopData.getInstance();

		//make selection according to user input
		switch (sel) {
		case "A": {
			// create customers
			Customer c1 = new Customer("Buraq", "0506754897");
			Customer c2 = new Customer("Isgav", "0532345344");
			Customer c3 = new Customer("Sinar", "0532345345");
			Customer c4 = new Customer("Aenat", "0542345346");
			Customer c5 = new Customer("Qai", "0552345347");
			Customer c6 = new Customer("San", "0582345348");
			existedShopData.getCustomers().add(c1);
			existedShopData.getCustomers().add(c2);
			existedShopData.getCustomers().add(c3);
			existedShopData.getCustomers().add(c4);
			existedShopData.getCustomers().add(c5);
			existedShopData.getCustomers().add(c6);


			//create countries
			Country country1 = new Country("spain", 10);
			Country country2 = new Country("austria",12);

			existedShopData.getCountries().add(country1);
			existedShopData.getCountries().add(country2);





			//predefined SoldThroughWebsite
			Product p1 = new SoldThroughWebsite("calculator" , 50, 70, 30, 30);
			Product p2 = new SoldThroughWebsite("headphone" , 200, 220, 35, 30);
			Product p3 = new SoldThroughWebsite("airpods" , 300, 330, 40, 30);
			existedShopData.getProducts().put(p1, "aidfk");
			existedShopData.getProducts().put(p2, "yuiop");
			existedShopData.getProducts().put(p3, "zxcvb");


			//predefined SoldInStore		
			Product p4 = new SoldInStore("galaxy s ultra 22", 4000 , 4500, 50, 270);
			Product p5 = new SoldInStore("apple pro max 15", 5000 , 5500, 50, 270);			
			Product p6 = new SoldInStore("lenovo 20 s", 5500 , 6000, 30, 500);
			existedShopData.getProducts().put(p4, "rtdfk");
			existedShopData.getProducts().put(p5, "jkiop");
			existedShopData.getProducts().put(p6, "plgvb");

			//predefined SoldToWholesalers
			Product p7 = new SoldToWholesalers("disk on key 128GB", 200 , 250, 65, 30);
			Product p8 = new SoldToWholesalers("disk on key 256Gb", 300 , 350, 75, 30);
			Product p9 = new SoldToWholesalers("disk on key 512GB", 400 , 450, 45, 30);
			existedShopData.getProducts().put(p7, "fgsdf");
			existedShopData.getProducts().put(p8, "cnuew");
			existedShopData.getProducts().put(p9, "olkji");

			Order o1 = new Order(c1, p1, 3, country1 , "standard");
			p1.getOrders().add(o1);
			Order o2 = new Order(c2, p1, 4, country2, "standard");
			p1.getOrders().add(o2);
			Order o3 = new Order(c3, p1, 2, country1, "express");
			p1.getOrders().add(o3);

			Order o4 = new Order(c4, p2, 2, country1, "standard");
			p2.getOrders().add(o4);
			Order o5 = new Order(c5, p2, 1, country2, "express");
			p2.getOrders().add(o5);
			Order o6 = new Order(c6, p2, 4, country1, "standard");
			p2.getOrders().add(o6);

			Order o7 = new Order(c6, p3, 1, country1, "standard");
			p3.getOrders().add(o7);
			Order o8 = new Order(c5, p3, 2, country2, "standard");
			p3.getOrders().add(o8);
			Order o9 = new Order(c4, p3, 1, country1, "express");
			p3.getOrders().add(o9);


			Order o10 = new Order(c1, p4, 3,"Customer");
			p4.getOrders().add(o10);
			Order o11 = new Order(c2, p4, 4,"Accountant");
			p4.getOrders().add(o11);
			Order o12 = new Order(c3, p4, 2,"Customer");
			p4.getOrders().add(o12);
			Order o13 = new Order(c4, p5, 2,"Accountant");
			p5.getOrders().add(o13);
			Order o14 = new Order(c5, p5, 1,"Customer");
			p5.getOrders().add(o14);
			Order o15 = new Order(c6, p5, 4,"Accountant");
			p5.getOrders().add(o15);
			Order o16 = new Order(c6, p6, 1,"Customer");
			p6.getOrders().add(o16);
			Order o17 = new Order(c5, p6, 2,"Accountant");
			p6.getOrders().add(o17);
			Order o18 = new Order(c4, p6, 1,"Customer");
			p6.getOrders().add(o18);


			Order o19 = new Order(c1, p7, 3);
			p7.getOrders().add(o19);
			Order o20 = new Order(c2, p7, 4);
			p7.getOrders().add(o20);
			Order o21 = new Order(c3, p7, 2);
			p7.getOrders().add(o21);
			Order o22 = new Order(c4, p8, 2);
			p8.getOrders().add(o22);
			Order o23 = new Order(c5, p8, 1);
			p8.getOrders().add(o23);
			Order o24 = new Order(c6, p8, 4);
			p8.getOrders().add(o24);
			Order o25 = new Order(c6, p9, 1);
			p9.getOrders().add(o25);
			Order o26 = new Order(c5, p9, 2);
			p9.getOrders().add(o26);
			Order o27 = new Order(c4, p9, 1);		
			p9.getOrders().add(o27);



			existedShopData.getAllOrders().add(o1);
			existedShopData.getAllOrders().add(o2);
			existedShopData.getAllOrders().add(o3);
			existedShopData.getAllOrders().add(o4);
			existedShopData.getAllOrders().add(o5);
			existedShopData.getAllOrders().add(o6);
			existedShopData.getAllOrders().add(o7);
			existedShopData.getAllOrders().add(o8);
			existedShopData.getAllOrders().add(o9);
			existedShopData.getAllOrders().add(o10);
			existedShopData.getAllOrders().add(o11);
			existedShopData.getAllOrders().add(o12);
			existedShopData.getAllOrders().add(o13);
			existedShopData.getAllOrders().add(o14);
			existedShopData.getAllOrders().add(o15);
			existedShopData.getAllOrders().add(o16);
			existedShopData.getAllOrders().add(o17);
			existedShopData.getAllOrders().add(o18);
			existedShopData.getAllOrders().add(o19);
			existedShopData.getAllOrders().add(o20);
			existedShopData.getAllOrders().add(o21);
			existedShopData.getAllOrders().add(o22);
			existedShopData.getAllOrders().add(o23);
			existedShopData.getAllOrders().add(o24);
			existedShopData.getAllOrders().add(o25);
			existedShopData.getAllOrders().add(o26);
			existedShopData.getAllOrders().add(o27);


			//create shipping companies
			ShippingCompany sc1= new DhlCompany("dhl company contact", "0504232323");
			ShippingCompany sc2= new FedxCompany("dhl company contact", "0504232323");
			existedShopData.getShipingCompanies().add(sc1);
			existedShopData.getShipingCompanies().add(sc2);



			System.out.println("6 clients,9 products, 27 orders, 2 countries, 2 shipping companies was entered into system successfully");
			break;
		}
		case "B": {


			Product new_product;
			int productType=inputManger.getUserInt("choose product Type: [0] Sold Through Website [1] Sold In Store [2] Sold To Whole Salers");
			String productName = inputManger.getUserString("enter product Name : ");
			int costPrice = inputManger.getUserInt("enter cost price : ");
			int sellingPrice = inputManger.getUserInt("enter selling price : ");
			int stock = inputManger.getUserInt("enter stock : ");
			int weight = inputManger.getUserInt("enter weight : ");
			String makat = inputManger.getUserString("enter product's makat: ");

			if (productType == 0) {
				//String shippingType = inputManger.getSpecificUserString("enter shipping type : express, standard", "express" , "standard");
				new_product = new SoldThroughWebsite(productName, costPrice, sellingPrice, stock, weight);
				existedShopData.getProducts().put(new_product, makat);
				System.out.println("your product was added successfully");
			}else if (productType == 1) {
				new_product = new SoldInStore(productName, costPrice, sellingPrice, stock, weight);
				existedShopData.getProducts().put(new_product, makat);
				System.out.println("your product was added successfully");		
			}else if (productType == 2) {
				new_product = new SoldToWholesalers(productName, costPrice, sellingPrice, stock, weight);
				existedShopData.getProducts().put(new_product, makat);
				System.out.println("your product was added successfully");	
			}


			Map<Product, String> products = existedShopData.getProducts();

			// Convert map to list of Map.Entry objects
			List<Map.Entry<Product, String>> entryList = new ArrayList<>(products.entrySet());

			// Sort the list based on the values using a custom comparator
			Collections.sort(entryList, new Comparator<Map.Entry<Product, String>>() {
				@Override
				public int compare(Map.Entry<Product, String> o1, Map.Entry<Product, String> o2) {
					// Compare the values of the entries lexicographically
					return o1.getValue().compareTo(o2.getValue());
				}
			});

			// Create a LinkedHashMap to preserve the order of the sorted entries
			Map<Product, String> sortedMap = new LinkedHashMap<>();
			for (Map.Entry<Product, String> entry : entryList) {
				sortedMap.put(entry.getKey(), entry.getValue());
			}

			existedShopData.setProducts(sortedMap);

			// Print the sorted map
			System.out.println("Sorted Products According to Makat:");
			for (Map.Entry<Product, String> entry : sortedMap.entrySet()) {
				System.out.println(entry.getKey().shortcutPrint() + ", Makat : " + entry.getValue());
			}


			break;

		}
		case "C": {

			String selectedProductToRemove = inputManger.getUserString("enter product name that you want to remove").toLowerCase();
			Map<Product, String> products = existedShopData.getProducts();
			// Iterator
			Iterator<Entry<Product, String> > new_Iterator= products.entrySet().iterator();

			boolean removed =false;
			// Iterating every set of entry in the HashMap
			while (new_Iterator.hasNext()) {
				Map.Entry<Product, String> new_Map = (Map.Entry<Product, String>)new_Iterator.next();

				if (new_Map.getKey().getProductname().toLowerCase().equals(selectedProductToRemove)) {
					products.remove(new_Map.getKey());
					removed = true;
					System.out.println("remove one product successfully");
					break;
				}

			}

			if (removed == false) {
				System.out.println("can not find product, try another name");

			}


			break;
		}
		case "D": {
			String selectedProduct = inputManger.getUserString("enter product name that you want to update : ").toLowerCase();
			int new_quantity = inputManger.getUserInt("enter new quantity that you want to update : ");

			Map<Product, String> products = existedShopData.getProducts();
			// Iterator
			Iterator<Entry<Product, String> > new_Iterator= products.entrySet().iterator();

			boolean updated =false;
			// Iterating every set of entry in the HashMap
			while (new_Iterator.hasNext()) {
				Map.Entry<Product, String> new_Map = (Map.Entry<Product, String>)new_Iterator.next();

				if (new_Map.getKey().getProductname().toLowerCase().equals(selectedProduct)) {
					Product productToUpdate = new_Map.getKey();
					int oldQuantity = productToUpdate.getStock();
					productToUpdate.setStock(oldQuantity + new_quantity);
					updated = true;
					System.out.println("the  stock was updated successfully");
				}

			}

			if (updated == false) {
				System.out.println("can not find product, try another name");

			}


			break;
		}
		case "F": {
			List<Product> selectedProducts;

			Order new_order= null;
			Customer c1 = new Customer("Buraq", "0506754897");

			//get corresponding products:
			int ProductType = inputManger.getUserInt("choose product Type: [0] Sold Through Website [1] Sold In Store [2] Sold To Whole Salers");
			selectedProducts = existedShopData.FilterProducts(ProductType);
			for(Product p : selectedProducts ) {
				System.out.println(p.shortcutPrint());
			}


			//the user must choose product
			String	ChoosedProduct = inputManger.getUserString("enter product name").toLowerCase();
			Product ChoosedProductObject = null;
			for (Product p : selectedProducts) {
				if (p.getProductname().toLowerCase().contains(ChoosedProduct) || p.getProductname().toLowerCase().equals(ChoosedProduct)) {
					ChoosedProductObject = p; 
				}
			}
			if (ChoosedProductObject == null) {
				System.out.println("can not find product that you want purshace");
				break;
			}

			//the user must choose order's quantity 
			int orderQuantity = inputManger.getUserInt("enter quantity that you want to purchase");
			if (orderQuantity > ChoosedProductObject.getStock()) {
				System.out.println("sorry, our stock dose not have enough products");
				break;

			}

			// sold though website
			if (ProductType == 0) {
				//select shipping type
				int shippingType = inputManger.getUserInt("choose shipping type : [0] standard, [1] express");

				//select destination country
				Country choosed_country = null;
				for (Country c : existedShopData.getCountries()) {
					System.out.println(c.getCountryName());
				}
				String entered_country_name = inputManger.getUserString("enter country name : ");
				for (Country c : existedShopData.getCountries()) {
					if (c.getCountryName().toLowerCase().contains(entered_country_name)) 
						choosed_country = c;
				}
				if (choosed_country == null) break;


				((SoldThroughWebsite)ChoosedProductObject).setDestCountry(choosed_country);				
				double cheapestPrice=((SoldThroughWebsite)ChoosedProductObject).chooseCheapestCompany(shippingType, existedShopData.getShipingCompanies(), orderQuantity);
				double total_order_money = cheapestPrice+  orderQuantity*ChoosedProductObject.getSelling_price();
				System.out.println("shipping cost : " + cheapestPrice + "$, "+ PriceConvertor.dollarlToShekel(cheapestPrice) + " NIS");			
				System.out.println("total cost : " + total_order_money + "$, "+ PriceConvertor.dollarlToShekel(total_order_money) + " NIS");
				new_order = new Order( c1, ChoosedProductObject, orderQuantity);
				ChoosedProductObject.setStock(ChoosedProductObject.getStock()- orderQuantity);

			}
			// sold in store
			else if (ProductType == 1) {
				int invoice_type = inputManger.getUserInt("[0] Customer, [1] Accountant");
				if (invoice_type == 0) {
					new_order = new Order(c1, ChoosedProductObject, orderQuantity, "Customer");
				}else if (invoice_type == 1) {
					new_order = new Order(c1, ChoosedProductObject, orderQuantity, "Accountant");
				}

				ChoosedProductObject.setStock(ChoosedProductObject.getStock()- orderQuantity);
				new_order.getOrderInvoice().printInvoice();
			}

			//sold to ware house
			else if(ProductType == 2) {
				new_order = new Order(c1, ChoosedProductObject, orderQuantity);
				ChoosedProductObject.setStock(ChoosedProductObject.getStock()- orderQuantity);
				double total_cost =  orderQuantity * ChoosedProductObject.getSelling_price();
				System.out.println("total cost : " + total_cost + "$, " + PriceConvertor.dollarlToShekel(total_cost) + "NIS");

			}


			//enter makat value : and does not allow repeated values for makat
			String orderMakatEntered = inputManger.getUserString("enter order's makat value");
			boolean result=new_order.setMakat(orderMakatEntered, existedShopData.getAllOrders());
			while (result == false) {
				orderMakatEntered = inputManger.getUserString("another order has same makat, enter new makat please");
				result=new_order.setMakat(orderMakatEntered, existedShopData.getAllOrders());
			}


			existedShopData.getAllOrders().add(new_order);

			break;
		}
		case "G": {
			List<Order> all_orders = existedShopData.getAllOrders();
			int entered_order_index=inputManger.getUserInt("which order do you want to remove? enter index");
			if(entered_order_index >= all_orders.size() && entered_order_index < 0) {
				System.out.println("wrong order's index");
				break;
			}

			else {
				int last_order_index = all_orders.size()-1;
				while(last_order_index >= entered_order_index) {
					Order current_order = all_orders.get(last_order_index);
					int order_quantity = current_order.getQuantity();
					Product order_product = current_order.getOrderProduct();
					Product main_product=existedShopData.searchForProductByName(order_product);
					main_product.setStock(main_product.getStock() + order_quantity);
					all_orders.remove(last_order_index);
					last_order_index--;

				}
			}

			System.out.println("remaining orders are :");
			for (Order o : all_orders) {
				System.out.println(o.toString());
			}


			break;
		}
		case "H": {
			String entered_makat = inputManger.getUserString("enter product's makat");
			Map<Product, String> products = existedShopData.getProducts();

			Iterator<Entry<Product, String> > new_Iterator= products.entrySet().iterator();

			boolean founded =false;
			// Iterating every set of entry in the HashMap
			while (new_Iterator.hasNext()) {
				Map.Entry<Product, String> new_Map = (Map.Entry<Product, String>)new_Iterator.next();

				if (new_Map.getValue().toLowerCase().contains(entered_makat) || new_Map.getValue().toLowerCase().equals(entered_makat) ) {
					Product founded_product = new_Map.getKey();
					founded_product.specificPrint();
					founded = true;

				}

			}

			if (founded == false) {
				System.out.println("can not find product, try another name");

			}
			break;	
		}
		case "I": {

			Map<Product, String> products = existedShopData.getProducts();

			Iterator<Entry<Product, String> > new_Iterator= products.entrySet().iterator();

			boolean founded =false;
			// Iterating every set of entry in the HashMap
			while (new_Iterator.hasNext()) {
				Map.Entry<Product, String> new_Map = (Map.Entry<Product, String>)new_Iterator.next();
				Product founded_product = new_Map.getKey();
				founded_product.specificPrint();
				founded = true;	
				System.out.print("#########################\n");

			}




			break;	
		}
		case "J": {
			String entered_productName = inputManger.getUserString("enter product's name").toLowerCase();
			Map<Product, String> products = existedShopData.getProducts();

			Iterator<Entry<Product, String> > new_Iterator= products.entrySet().iterator();

			boolean founded = false;
			// Iterating every set of entry in the HashMap
			while (new_Iterator.hasNext()) {
				Map.Entry<Product, String> new_Map = (Map.Entry<Product, String>)new_Iterator.next();

				if (new_Map.getKey().getProductname().toLowerCase().equals(entered_productName)) {
					Product founded_product = new_Map.getKey();
					founded_product.printOrderProfit();
					founded = true;
					break;
				}

			}

			if (!founded)
				System.out.println("can not find product, try another name");


			break;
		}
		case "K": {
			int userChoice = inputManger.getUserInt("[0] take backup of system, [1] restore back up");
			if (userChoice == 0) {
				existedShopData.takeBackup();
			}else if (userChoice == 1) {
				existedShopData.restoreBackup();
			}


			break;
		}
		case "E": {
			isOn = false;
			break;
		}
		default: 
			break;
		}	
	}

}
