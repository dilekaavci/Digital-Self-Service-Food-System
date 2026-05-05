package Main;
import GUI.PurchaseFrame;
import GUI.MenuFrame;

public class FoodOrderMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		PurchaseFrame pf=new PurchaseFrame();
        MenuFrame mf=new MenuFrame(pf);
        mf.setVisible(true);
     
	}

}
