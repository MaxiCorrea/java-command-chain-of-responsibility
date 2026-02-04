package application.usecase;

import application.chain.RefundHandler;
import application.command.RefundOrderCommand;

public class RefundOrderUseCase {

	private final RefundHandler handler;
	
	public RefundOrderUseCase(
			final RefundHandler handler) {
		this.handler = handler;
	}
	
	public void execute(
			final RefundOrderCommand command) {
		handler.handle(command);
	}
	
}
