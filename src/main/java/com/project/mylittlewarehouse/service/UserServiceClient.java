package com.project.mylittlewarehouse.service;

import com.project.mylittlewarehouse.DTO.UserDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class UserServiceClient {
    
    private final WebClient webClient;
    
    public UserServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }
    
    public UserDTO getUserById(Long userId) {
        return webClient.get()
                        .uri("/api/v1/users/{id}", userId)
                        .retrieve()
                        .bodyToMono(UserDTO.class)
                        .block();
    }
}
