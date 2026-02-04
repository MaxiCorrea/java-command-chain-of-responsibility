package domain;

public class Order {

	public static final Order paid(
			final Long id) {
		return new Order(id, OrderStatus.PAID);
	}
	
	public static final Order pending(
			final Long id) {
		return new Order(id, OrderStatus.PENDING);
	}
	
	private final Long id;
	private OrderStatus status;
	
	private Order(
			final Long id,
			final OrderStatus status) {
		this.id = id;
		this.status = status;
	}
	
	public boolean isPaid() {
		return status == OrderStatus.PAID;
	}

	public boolean isRefunded() {
		return status == OrderStatus.REFUNDED;
	}
	
	public void refund() {
		if(!isPaid())
			throw new IllegalStateException("Order not paid");
		this.status = OrderStatus.REFUNDED;
	}

	public Long getId() {
		return id;
	}
	
}
