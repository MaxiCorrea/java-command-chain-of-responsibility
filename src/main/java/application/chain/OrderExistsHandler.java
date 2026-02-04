package application.chain;

import application.command.RefundOrderCommand;
import application.port.OrderRepository;

public class OrderExistsHandler extends AbstractRefundHandler {

	private final OrderRepository repository;
	
	public OrderExistsHandler(
			final OrderRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public void handle(
			final RefundOrderCommand command) {
		if(!repository.exists(command.getOrderId()))
			throw new IllegalStateException("Order not found");
		
		super.next(command);
	}

}
