package com.pragma.powerup.infrastructure.input.rest;

import com.pragma.powerup.application.dto.request.CreateOrderRequestDto;
import com.pragma.powerup.application.dto.request.OrderResponseDto;
import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.handler.OrderHandler;
import com.pragma.powerup.domain.genericUtil.OrderStatus;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/plazoleta-core/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderHandler orderHandler;

    @PreAuthorize("hasRole('CLIENT')")
    @PostMapping
    public ResponseEntity<Void> createOrder(
            @RequestBody CreateOrderRequestDto request
    ) {
        orderHandler.createOrder(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping
    public List<OrderResponseDto> getOrders(@RequestParam OrderStatus estado,
                                            @RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "10") int size){
        PaginationQuery pagination =
                new PaginationQuery(page, size);
        return orderHandler.getOrders(estado, pagination );

    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @PatchMapping("/{orderId}/assign")
    public ResponseEntity<Void> assignOrderToEmployee(@PathVariable Long orderId){
        orderHandler.assignOrderToEmployee(orderId);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @PatchMapping("{orderId}/ready")
    public ResponseEntity<Void> markOrderAsReady(
            @PathVariable Long orderId
    ) {
        orderHandler.setOrderAsReady(orderId);
        return ResponseEntity.noContent().build();
    }

}
