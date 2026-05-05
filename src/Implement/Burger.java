package Implement;

public class Burger extends MenuItem{
	 private String portionSize;

	public Burger(int itemId, String name, double price, int stock, String category, String portionSize) {
		super(itemId, name, price, stock, category);
		this.portionSize=portionSize;
	}
	
	public String getPortionSize() {
	    return portionSize;
	}

	public double calculatePrice() {
		double extraPrice=50;
		if(portionSize.equalsIgnoreCase("s")) {
			return price;
		}else if(portionSize.equalsIgnoreCase("m")) {
			return price+extraPrice;
		}else if(portionSize.equalsIgnoreCase("l")) {
			return price+(extraPrice*2);
		}
		else
			return price;
	}


	@Override
	public String toString() {
		return super.toString()+"PortionSize: " + portionSize + "\n";
	}
	 
	 
	 
	}

