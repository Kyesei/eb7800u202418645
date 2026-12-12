package com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest;

import com.agroflow.irrigation.platform.u202418645.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202418645.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.transform.WaterStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/water-stations", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Water Stations", description = "Water supply station volume and availability endpoints")
public class WaterStationsController {

    private final WaterStationQueryService waterStationQueryService;

    public WaterStationsController(WaterStationQueryService waterStationQueryService) {
        this.waterStationQueryService = waterStationQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all water stations", description = "Retrieves all water stations with their calculated availability status.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Water stations retrieved successfully")
    })
    public ResponseEntity<List<WaterStationResource>> getAllWaterStations() {
        var stations = waterStationQueryService.handle(new GetAllWaterStationsQuery());
        var resources = stations.stream()
                .map(WaterStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}