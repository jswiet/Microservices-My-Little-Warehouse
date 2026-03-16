package com.project.mylittlewarehouse.DTO;

public record UserDTO(
        Long id,
        String firstName,
        String lastName,
        String email,
        AddressDTO address
) {
}
