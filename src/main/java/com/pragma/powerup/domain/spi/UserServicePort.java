package com.pragma.powerup.domain.spi;

import com.pragma.powerup.infrastructure.out.client.model.UserResponse;

public interface UserServicePort {
    UserResponse getRoleById(Long id);
    long getBossIdByEmployeeId();
}
