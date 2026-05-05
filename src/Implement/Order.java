package Implement;

import java.util.ArrayList;

public class Order {
private int orderId;
private  String customerName;
private  ArrayList<MenuItem> items=new ArrayList<MenuItem>();
private  String orderDate;
private static int orderCount=0;

public Order(String customerName,String orderDate) {
	this.orderId = ++orderCount;
	this.customerName = customerName;
	this.orderDate = orderDate;
	this.items=new ArrayList<>();
}

public void addItem(MenuItem item) {
	if(item !=null && item.isAvailable()) {
		items.add(item);
		item.reduceStock(1);
		System.out.println(item.getName()+ " added to order. ");
	}else {
		System.out.println("Error: Product is unavailable or out of stock.!");
	}
}

public boolean searchItem(int itemId) {
	MenuItem toRemove=null;
	for(MenuItem item: items) {
		if( item.getItemId()==itemId) {
			toRemove=item;
			items.remove(toRemove);
			return true;
		}
	}
	return false;
}

public double calculateTotalPrice() {
	double total=0;
	for(MenuItem item:items) {
		total+=item.calculatePrice();
	}
	return total;
}

public String toString() {
	return "Order no:" +orderId+ "\nCustomer: "+customerName+ 
			"\n Date:"+orderDate+"\n Total: "+ calculateTotalPrice() +" TL";
}

public int getOrderId() { return orderId; }
public String getCustomerName() { return customerName; }

}

