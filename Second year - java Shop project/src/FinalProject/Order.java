package FinalProject;

import java.io.Serializable;
import java.util.*;

import shopProducts.Product;
import shopProducts.SoldThroughWebsite;

public class Order  implements Serializable{

	private Customer customer;
	private Product orderProduct;
	private int quantity;
	private Invoice orderInvoice; 
	private List<OrderMemento> orderMementos;
	private String orderMakat;


	//constructor
	public Order(Customer customer, Product orderProduct , int quantity) throws NullPointerException, IllegalArgumentException {
		//deny build order object when product is null
		if (orderProduct == null) {
			throw new NullPointerException();
		}

		else {
			if (quantity > orderProduct.getStock()) {
				throw new IllegalArgumentException();
			}else {
				this.customer = customer;
				this.orderProduct =new Product ( orderProduct);
				this.quantity = quantity;
				this.orderInvoice = null;
				this.orderMementos = new ArrayList<OrderMemento>();
				this.orderMakat = null;
			}
		}

	}

	//constructor for Sold through website products
	public Order(Customer customer, Product orderProduct , int quantity , Country destinationCountry , String shippingType) throws NullPointerException, IllegalArgumentException {
		//deny build order object when product is null
		if (orderProduct == null) {
			throw new NullPointerException();
		}

		else {
			if (quantity > orderProduct.getStock()) {
				throw new IllegalArgumentException();
			}else {
				this.customer = customer;
				this.orderProduct =new SoldThroughWebsite (orderProduct, destinationCountry, shippingType);
				this.quantity = quantity;
				this.orderInvoice = null;
				this.orderMementos = new ArrayList<OrderMemento>();
				this.orderMakat = null;
			}
		}

	}
	
	
	
	public Order(Customer customer, Product orderProduct , int quantity , String invoiceFormat) {
		if (orderProduct == null) {
			throw new NullPointerException();
		}

		else {
			if (quantity > orderProduct.getStock()) {
				throw new IllegalArgumentException();
			}else {
				this.customer = customer;
				this.orderProduct =new Product (orderProduct);
				this.quantity = quantity;
				this.orderInvoice = new Invoice(this.customer, this.orderProduct , this.quantity, invoiceFormat );
				this.orderMementos = new ArrayList<OrderMemento>();
				this.orderMakat = null;
			}
		}	

	}


	public void printDeleteOrderToCustomer() {
		System.out.println("dear customer " + this.customer.getCustomerName() + " , your order is cancelled because problem in the warehouse ");
	}

	//copy constructor
	public Order(Order other) {
		this.customer = other.customer;
		this.orderProduct = other.orderProduct;
		this.quantity = other.quantity;
		if (other.orderInvoice != null) { 
			this.orderInvoice = other.orderInvoice;
		}else {
			this.orderInvoice = null;
		}
		if (other.orderMakat != null) {
			this.orderMakat = other.orderMakat;
		}else
			this.orderMakat = null;
	}




	// Method to create a Memento
	public void createOrderMemento() {
		this.orderMementos.add(new OrderMemento(this.customer, this.orderProduct, this.orderInvoice, this.quantity));
	}

	// Method to restore the state from a Memento
	public boolean restoreMemento(int memntoIndex) {
		if (this.orderMementos.size() == 0) {
			return false;  
		}else {
			if (memntoIndex < this.orderMementos.size() && memntoIndex >=0) {
				OrderMemento memento=this.orderMementos.get(memntoIndex);
				this.customer = memento.getCustomer();
				this.orderProduct = memento.getProduct();
				this.orderInvoice = memento.getInvoice();
				this.quantity = memento.getQuantity();
				return true;

			}else {
				return false;
			}
		}


	}


	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Product getOrderProduct() {
		return orderProduct;
	}
	public void setOrderProduct(Product orderProduct) {
		this.orderProduct = orderProduct;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public Invoice getOrderInvoice() {
		return orderInvoice;
	}

	public void setOrderInvoice(Invoice orderInvoice) {
		this.orderInvoice = orderInvoice;
	}



	@Override
	public String toString() {
		return "Order [customer=" + customer + ", orderProduct=" + orderProduct + ", quantity=" + quantity
				+ ", orderInvoice=" + orderInvoice + "]";
	}



	//public abstract double totalOrderSum();

	public String getMakat() {
		return this.orderMakat;
	}


	public boolean setMakat(String newMakatValue, List<Order> allOrders) {
		boolean result = true;
		for (Order o : allOrders) {
			if (o.getMakat() != null)
			if ( o.getMakat().equals(newMakatValue)) {
				result = false;
			}
		}

		if (result) this.orderMakat = newMakatValue;
		return result;

	}

}
