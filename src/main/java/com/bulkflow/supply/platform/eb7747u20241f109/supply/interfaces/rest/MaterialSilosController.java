package com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.resources.MaterialSiloResource;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.transform.MaterialSiloResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/material-silos", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Material Silos", description = "Consult material silo availability")
@RequiredArgsConstructor
public class MaterialSilosController {
    private final MaterialSiloQueryService queryService;

    @GetMapping
    @Operation(summary = "Get all material silos", responses = @ApiResponse(responseCode = "200", description = "Current material silo collection"))
    public ResponseEntity<List<MaterialSiloResource>> getAllMaterialSilos() {
        return ResponseEntity.ok(queryService.handle(new GetAllMaterialSilosQuery()).stream()
                .map(MaterialSiloResourceFromEntityAssembler::toResourceFromEntity).toList());
    }
}