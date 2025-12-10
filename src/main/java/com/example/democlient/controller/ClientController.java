package com.example.democlient.controller;

import com.example.democlient.model.ClientUser;
import com.example.democlient.model.ClientUserList;
import com.example.democlient.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/client")
public class ClientController {
    @Autowired
    private ClientService clientService;

    @GetMapping("/user/{userId}")
    public Mono<ClientUser> user(@PathVariable("userId") Integer userId) {
        return clientService.getClientUser(userId);
    }

    @GetMapping("/users")
    public Mono<ClientUserList> users() {
        return clientService.getClientUsers();
    }
}
