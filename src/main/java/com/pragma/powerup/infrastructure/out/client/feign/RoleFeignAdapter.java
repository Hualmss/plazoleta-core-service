package com.pragma.powerup.infrastructure.out.client.feign;

import com.pragma.powerup.domain.spi.UserServicePort;
import com.pragma.powerup.infrastructure.out.client.model.UserResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;


public class RoleFeignAdapter implements UserServicePort {

    private final RoleFeignClient feignClient;

    public RoleFeignAdapter(RoleFeignClient feignClient) {
        this.feignClient = feignClient;
    }

    @Override
    public UserResponse getRoleById(Long id) {
        return feignClient.getRoleById(id);
    }

    @Override
    public long getBossIdByEmployeeId() {
        return feignClient.getBossByEmployeeId();
    }
}
