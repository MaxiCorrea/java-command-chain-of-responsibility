package application.chain;

import application.command.RefundOrderCommand;

public interface RefundHandler {

	void handle(RefundOrderCommand command);
	
	void next(RefundHandler next);
	
}
