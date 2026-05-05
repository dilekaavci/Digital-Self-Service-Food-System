package Interface;

public interface StockManageable {
	boolean isAvailable();
	void reduceStock(int amount);
	void increaseStock(int amount);

}
