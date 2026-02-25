package com.example.openfiegn.service;

import com.example.openfiegn.client.UserClient;
import com.example.openfiegn.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final UserClient userClient;

    public String createOrder(Long userId){
        User user = userClient.getUserById(userId);
        return "Order created for user: " + user.getName();
    }

}
