package application.chain;

import application.command.RefundOrderCommand;
import application.port.OrderRepository;
import domain.Order;

public class ExecuteRefundHandler extends AbstractRefundHandler {

	private final OrderRepository repository;
	
	public ExecuteRefundHandler(
			final OrderRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public void handle(
			final RefundOrderCommand command) {
		Order order = repository.findById(command.getOrderId());
		order.refund();
		repository.save(order);
		super.next(command);
	}

}
