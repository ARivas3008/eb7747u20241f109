package com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.transform.ResponseEntityAssembler;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.transaction.TransactionSystemException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final ResponseEntityAssembler assembler;
    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleInvalid(IllegalArgumentException exception) {
        return assembler.toErrorResponse(400, exception.getMessage() == null ? "request.invalid" : exception.getMessage());
    }
    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentNotValidException.class})
    public ResponseEntity<Object> handleInvalidBody(Exception exception) {
        return assembler.toErrorResponse(400, "request.invalid");
    }
    @ExceptionHandler({OptimisticLockingFailureException.class, PessimisticLockingFailureException.class,
            DataIntegrityViolationException.class})
    public ResponseEntity<Object> handleConflict(Exception exception) {
        return assembler.toErrorResponse(409, "order.conflict");
    }
    @ExceptionHandler(TransactionSystemException.class)
    public ResponseEntity<Object> handleTransaction(TransactionSystemException exception) {
        LOGGER.error("Transaction failed", exception);
        return assembler.toErrorResponse(500, "request.unexpected");
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleUnexpected(Exception exception) {
        LOGGER.error("Request failed", exception);
        return assembler.toErrorResponse(500, "request.unexpected");
    }
}