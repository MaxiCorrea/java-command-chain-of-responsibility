package domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class OrderTest {

	@Test
	void shoudRefundPaidOrder() {
		Order order = Order.paid(Long.valueOf(1));
		order.refund();
		assertTrue(order.isRefunded());
	}

	@Test
	void shoudNotRefundUnpaidOrder() {
		Order order = Order.pending(Long.valueOf(1));
		assertThrows(IllegalStateException.class, order::refund);
	}

}
