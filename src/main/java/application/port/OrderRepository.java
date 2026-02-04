package application.port;

import domain.Order;

public interface OrderRepository {

	boolean exists(Long orderId);

	Order findById(Long orderId);

	void save(Order order);
	
}
