package application.chain;

import application.command.RefundOrderCommand;
import application.port.OrderRepository;
import domain.Order;

public class OrderStateHandler extends AbstractRefundHandler {

	private final OrderRepository repository;
	
	public OrderStateHandler(
			final OrderRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public void handle(
			final RefundOrderCommand command) {
		Order order = repository.findById(command.getOrderId());
		if(!order.isPaid())
			throw new IllegalStateException("Order is not paid");
		
		super.next(command);
	}

}
