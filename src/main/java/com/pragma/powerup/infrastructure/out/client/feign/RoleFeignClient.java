package com.pragma.powerup.infrastructure.out.client.feign;

import com.pragma.powerup.infrastructure.out.client.model.UserResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "role-service",
        url = "${services.role-service.url}",
        configuration = FeignConfig.class
)
public interface RoleFeignClient {

    @GetMapping("/users/{id}")
    UserResponse getRoleById(@PathVariable Long id);

    @GetMapping("/employee/getBoss")
    long getBossByEmployeeId();
}