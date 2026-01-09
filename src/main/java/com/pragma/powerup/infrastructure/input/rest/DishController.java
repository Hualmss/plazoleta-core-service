package com.pragma.powerup.infrastructure.input.rest;

import com.pragma.powerup.application.dto.request.DishRequestDto;
import com.pragma.powerup.application.dto.request.DishUpdateRequestDto;
import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.dto.request.UpdateDishStatusRequestDto;
import com.pragma.powerup.application.dto.response.DishResponseDto;
import com.pragma.powerup.application.handler.DishHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.websocket.server.PathParam;
import java.util.List;

@PreAuthorize("hasRole('OWNER')")
@RestController
@RequestMapping("/plazoleta-core/restaurant/dish")
@RequiredArgsConstructor
public class DishController {
    private final DishHandler dishHandler;
    @Operation(summary = "Add a new dish")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "dish created", content = @Content),
            @ApiResponse(responseCode = "409", description = "dish already exists", content = @Content)
    })

    @PostMapping("/")
    public ResponseEntity<Void> saveDish(@RequestBody DishRequestDto dishRequestDto) {
        dishHandler.saveDish(dishRequestDto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing dish")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "dish updated", content = @Content),
            @ApiResponse(responseCode = "404", description = "dish not found", content = @Content)
    })
    @PutMapping("/")
    public ResponseEntity<Void> updateDish(@RequestBody DishUpdateRequestDto dishUpdateRequestDto) {
        dishHandler.updateDish(dishUpdateRequestDto);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Update an existing dish")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "dish updated", content = @Content),
            @ApiResponse(responseCode = "404", description = "dish not found", content = @Content)
    })
    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> enableDish(@PathVariable Long id, @RequestBody UpdateDishStatusRequestDto updateDishStatusRequestDto) {
        dishHandler.updateDishStatus(updateDishStatusRequestDto, id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('CLIENT')")
    @Operation(summary = "List dishes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of dishes", content = @Content),
            @ApiResponse(responseCode = "404", description = "dish not found", content = @Content)
    })
    @GetMapping("/{restaurantId}/dishes")
    public ResponseEntity<List<DishResponseDto>> getRestaurantMenu(
            @PathVariable Long restaurantId,
            @RequestParam(required = false) String categoria,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        System.out.println(categoria + "-"+ restaurantId);
        PaginationQuery pagination = new PaginationQuery(page, size);
        List<DishResponseDto>menu = dishHandler.getMenuByRestaurant(
                restaurantId,
                categoria,
                pagination
        );
        return ResponseEntity.ok(menu);


    }



}
