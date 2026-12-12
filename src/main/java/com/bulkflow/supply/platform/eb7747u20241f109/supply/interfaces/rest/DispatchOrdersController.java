package com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.resources.CreateDispatchOrderResource;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.resources.DispatchOrderResource;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.transform.CreateDispatchOrderCommandFromResourceAssembler;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.transform.DispatchOrderResourceFromEntityAssembler;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.resources.MessageResource;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/dispatch-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Dispatch Orders", description = "Reserve material quantity")
@RequiredArgsConstructor
public class DispatchOrdersController {
    private final DispatchOrderCommandService commandService;
    private final ResponseEntityAssembler responseAssembler;

    @PostMapping
    @Operation(summary = "Register a dispatch order", responses = {
            @ApiResponse(responseCode = "201", description = "Created and committed",
                    content = @Content(schema = @Schema(implementation = DispatchOrderResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content(schema = @Schema(implementation = MessageResource.class))),
            @ApiResponse(responseCode = "404", description = "Silo not found", content = @Content(schema = @Schema(implementation = MessageResource.class))),
            @ApiResponse(responseCode = "409", description = "Unavailable or concurrent order", content = @Content(schema = @Schema(implementation = MessageResource.class))),
            @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient quantity", content = @Content(schema = @Schema(implementation = MessageResource.class)))
    })
    public ResponseEntity<Object> createDispatchOrder(@RequestBody CreateDispatchOrderResource resource) {
        var result = commandService.handle(CreateDispatchOrderCommandFromResourceAssembler.toCommandFromResource(resource));
        return result.match(order -> ResponseEntity.status(HttpStatus.CREATED).body(
                        (Object) DispatchOrderResourceFromEntityAssembler.toResourceFromEntity(order)),
                responseAssembler::toResponseFromError);
    }
}