package infrastructure.chain;

import application.chain.ExecuteRefundHandler;
import application.chain.OrderExistsHandler;
import application.chain.OrderStateHandler;
import application.chain.RefundHandler;
import application.port.OrderRepository;

public class RefundChainFactory {

	public static RefundHandler build(
			final OrderRepository orderRepository) {
		RefundHandler exists = new OrderExistsHandler(orderRepository);
		RefundHandler state = new OrderStateHandler(orderRepository);
		RefundHandler execute = new ExecuteRefundHandler(orderRepository);
		exists.next(state);
		state.next(execute);
		return exists;
	}
	
}
