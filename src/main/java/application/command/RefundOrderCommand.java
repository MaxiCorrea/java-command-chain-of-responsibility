package application.command;

public class RefundOrderCommand {

	private final Long orderId;
	
	public RefundOrderCommand(
			final Long orderId) {
		this.orderId = orderId;
	}
	
	public Long getOrderId() {
		return orderId;
	}
}
