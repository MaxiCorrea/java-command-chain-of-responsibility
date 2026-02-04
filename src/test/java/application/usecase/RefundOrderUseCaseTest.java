package application.usecase;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import application.chain.RefundHandler;
import application.command.RefundOrderCommand;
import application.port.OrderRepository;
import domain.Order;
import infrastructure.chain.RefundChainFactory;

class RefundOrderUseCaseTest {

	@Test
	void shouldRefundOrderSuccessfull() {
		Order order = Order.paid(Long.valueOf(1));
		OrderRepository orderRepository = Mockito.mock(OrderRepository.class);
		RefundHandler handler = RefundChainFactory.build(orderRepository);
		Mockito.when(orderRepository.exists(Long.valueOf(1))).thenReturn(true);
		Mockito.when(orderRepository.findById(Long.valueOf(1))).thenReturn(order);
		RefundOrderUseCase usecase = new RefundOrderUseCase(handler);
		usecase.execute(new RefundOrderCommand(Long.valueOf(1)));
		assertTrue(order.isRefunded());
	}

	@Test
	void shouldFailIfOrderNotExists() {
		Order order = Order.paid(Long.valueOf(1));
		OrderRepository orderRepository = Mockito.mock(OrderRepository.class);
		RefundHandler handler = RefundChainFactory.build(orderRepository);
		Mockito.when(orderRepository.exists(Long.valueOf(1))).thenReturn(false);
		Mockito.when(orderRepository.findById(Long.valueOf(1))).thenReturn(order);
		assertThrows(IllegalStateException.class, () -> {
			RefundOrderUseCase usecase = new RefundOrderUseCase(handler);
			usecase.execute(new RefundOrderCommand(Long.valueOf(1)));
		});
	}
	
}
