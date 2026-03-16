package com.project.mylittlewarehouse.DTO;

public record AddressDTO(
        String country,
        String city,
        String street,
        String postCode
) {
}
