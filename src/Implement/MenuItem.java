package Implement;
import Interface.*;

public abstract class MenuItem implements StockManageable {
protected int itemId;
protected String name;
protected double price;
protected int stock;
protected String category;

private static int itemCount=0;

public MenuItem(int itemId, String name, double price, int stock, String category) {
	this.itemId = itemId;
	this.name = name;
	this.price = price;
	this.stock = stock;
	this.category = category;
}


public boolean isAvailable() {
	return stock>0;
}

public void reduceStock(int amount) {
	stock-=amount;
}
public void increaseStock(int amount) {
	stock+=amount;
}

public double calculatePrice(){return price;};

@Override
public String toString() {
	return "Item Id: " + itemId + "\nName: " + name + "\nPrice: " + price + "\nStock: " + stock + "\nCategory: "
			+ category + "\n";
}

public String getName() {
	return name;
}

public int getItemId() {
	return itemId;
}


}

