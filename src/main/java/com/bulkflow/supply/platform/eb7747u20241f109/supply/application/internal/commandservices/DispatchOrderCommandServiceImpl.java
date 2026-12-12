package com.bulkflow.supply.platform.eb7747u20241f109.supply.application.internal.commandservices;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.exceptions.DispatchRuleViolationException;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.repositories.MaterialSiloRepository;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.repositories.DispatchOrderRepository;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.application.result.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import static com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.exceptions.DispatchRuleViolationException.Reason.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class DispatchOrderCommandServiceImpl implements DispatchOrderCommandService {
    private final DispatchOrderRepository dispatchOrderRepository;
    private final MaterialSiloRepository materialSiloRepository;

    @Override
    @Transactional
    public Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command) {
        DispatchOrder order;
        try {
            order = new DispatchOrder(command.siloId(), command.productionLineCode(),
                    command.requestedQuantity(), command.requestedAt());
        } catch (IllegalArgumentException exception) {
            return Result.failure(ApplicationError.validationError(exception.getMessage()));
        }

        boolean writesStarted = false;
        try {
            var silo = materialSiloRepository.findById(order.getSiloId())
                    .orElseThrow(() -> new DispatchRuleViolationException(NOT_FOUND));
            silo.validateDispatch(order.getRequestedQuantity());
            writesStarted = true;
            return Result.success(dispatchOrderRepository.save(order));
        } catch (DispatchRuleViolationException exception) {
            if (writesStarted) TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(switch (exception.getReason()) {
                case NOT_FOUND -> ApplicationError.notFound("silo.notFound");
                case UNAVAILABLE -> ApplicationError.conflict("silo.unavailable");
                case UNIT_MISMATCH -> ApplicationError.unprocessable("quantity.unitMismatch");
                case INSUFFICIENT -> ApplicationError.unprocessable("quantity.insufficient");
            });
        }
        // All other runtime exceptions escape the transactional boundary, causing rollback.
    }
}