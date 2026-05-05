package Implement;

public class Dessert extends MenuItem{
	 private String milkOrChocolate;

	public Dessert(int itemId, String name, double price, int stock, String category,String milkOrChocolate) {
		super(itemId, name, price, stock, category);
	      this.milkOrChocolate=milkOrChocolate;
	}

	public String getMilkOrChocolate() {
	    return milkOrChocolate;
	}

	public double calculatePrice() {
		
		if(milkOrChocolate.equalsIgnoreCase("milk")) {
			return price;
		}else {
			return price+20;
		}
		
	}


	@Override
	public String toString() {
		return super.toString()+"Milk Or Chocolate: " + milkOrChocolate + "\n";
	}
	 
	 
	 
	 
	}
