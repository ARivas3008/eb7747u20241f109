package com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.transform;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.resources.MessageResource;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ResponseEntityAssembler {
    private final MessageSource messages;

    public ResponseEntity<Object> toResponseFromError(ApplicationError error) {
        int status = switch (error.code()) {
            case VALIDATION_ERROR -> 400;
            case NOT_FOUND -> 404;
            case CONFLICT -> 409;
            case UNPROCESSABLE -> 422;
        };
        return toErrorResponse(status, error.message());
    }
    public ResponseEntity<Object> toErrorResponse(int status, String key) {
        var locale = LocaleContextHolder.getLocale();
        var message = messages.getMessage(key, null,
                messages.getMessage("request.invalid", null, locale), locale);
        return ResponseEntity.status(status).body(new MessageResource(status, message));
    }
}