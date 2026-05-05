package Implement;

public class Drink extends MenuItem{
	  private boolean isCold;

	  
	  
	  public double calculatePrice() {
		  
		  if(isCold) {
			  return price+10;
		  }
		  return price;
	  }
	  
	  public boolean isCold() {
		    return isCold;
		}
	  
	  
	public Drink(int itemId, String name, double price, int stock, String category,boolean isCold) {
		super(itemId, name, price, stock, category);
		this.isCold=isCold;
	}


	@Override
	public String toString() {
	    String coldStatus;

	    if (isCold) {
	        coldStatus = "Yes";
	    } else {
	        coldStatus = "No";
	    }

	    return super.toString() +
	           "Is Cold: " + coldStatus + "\n";
	}
	  
	}
