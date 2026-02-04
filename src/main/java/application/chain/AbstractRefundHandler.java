package application.chain;

import application.command.RefundOrderCommand;

public abstract class AbstractRefundHandler implements RefundHandler {

	private RefundHandler next;
	
	@Override
	public void next(
			final RefundHandler next) {
		this.next = next;
	}

	protected void next(
			final RefundOrderCommand command) {
		if(next != null)
			next.handle(command);
	}
	
}
