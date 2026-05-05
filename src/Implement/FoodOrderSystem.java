package Implement;

import java.util.ArrayList;

public class FoodOrderSystem {
   private static ArrayList<Order> orders=new ArrayList<Order>();
   private static ArrayList<MenuItem> menuItems=new ArrayList<MenuItem>();
   
   
   public static void addMenuItem(MenuItem m) {
	   menuItems.add(m);
   }
   
   public static boolean deleteMenuItem(int itemId) {
	 for(int i=0; i< menuItems.size();i++) {
		 if(menuItems.get(i).getItemId()==itemId)
				 menuItems.remove(i);
		          return true;
	 }
	 return false;
   }
   
   public static MenuItem searchMenuItem(int itemId) {
	   for(MenuItem item: menuItems) {
		   if(item.getItemId()==itemId)
			   return item;
	   }
	   return null;
   }
   
   public static String displayMenus() {
	   String output="-----UPDATED MENU------\n";
	   for(MenuItem item: menuItems) {
		   output+=item.toString()+ "\n";
	   }
	   return output;
   }
   
   public static void addOrder(Order order) {
	    orders.add(order);
	}
   
   public static String displayAllReceipts() {
	   String out="------All Receipts-------";
	   for(Order order:orders) {
		   out+=order.toString() +"\n";
	   }
	   return out;
   }
   
   public double calculateTotalRevenue() {
	   double totalRevenue=0;
	   for(Order order: orders) {
		   totalRevenue+=order.calculateTotalPrice();
	   }
	   return totalRevenue;
   }

public static boolean checkMenuItems() {
	if(menuItems.isEmpty())
		return false;
	else
	   return true;
}

public static boolean loadDefaultMenuItems() {
    if (!menuItems.isEmpty()) {
        return false;
    }

    menuItems.add(new Burger(1, "Classic Burger", 180.0, 20, "Burger", "Medium"));
    menuItems.add(new Burger(2, "Cheese Burger", 210.0, 15, "Burger", "Large"));
    menuItems.add(new Burger(3, "Chicken Burger", 190.0, 18, "Burger", "Medium"));

    menuItems.add(new Dessert(4, "Chocolate Cake", 120.0, 10, "Dessert", "Chocolate"));
    menuItems.add(new Dessert(5, "Milk Pudding", 90.0, 12, "Dessert", "Milk"));

    menuItems.add(new Drink(6, "Cola", 45.0, 30, "Drink", true));
    menuItems.add(new Drink(7, "Tea", 30.0, 25, "Drink", false));

    return true;
}
   
   
   
}

