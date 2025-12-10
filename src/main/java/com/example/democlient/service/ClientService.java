package com.example.democlient.service;

import com.example.democlient.model.ClientUser;
import com.example.democlient.model.ClientUserList;
import com.example.democlient.repository.GatewayClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ClientService {
    @Autowired
    private GatewayClient gatewayClient;

    public Mono<ClientUser> getClientUser(Integer userId) {
        return gatewayClient.get("/gateway/user/" + userId)
                .map(data -> new ClientUser(
                        (Integer) data.get("userId"),
                        (String) data.get("fullName"),
                        (String) data.get("contact")
                ));
    }

    public Mono<ClientUserList> getClientUsers() {
        return gatewayClient.get("/gateway/users")
                .map(raw -> {
                    List<Map<String, Object>> usersRaw = (List<Map<String, Object>>) raw.get("users");
                    List<ClientUser> users = usersRaw.stream()
                            .map(u -> new ClientUser((Integer) u.get("userId"), (String) u.get("fullName"), (String) u.get("contact")))
                            .collect(Collectors.toList());
                    return new ClientUserList(users);
                });
    }
}

