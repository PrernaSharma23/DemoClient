package com.example.democlient.model;

import java.util.List;

public class ClientUserList {
    private List<ClientUser> users;

    public ClientUserList() {}

    public ClientUserList(List<ClientUser> users) { this.users = users; }
    public List<ClientUser> getUsers() { return users; }
    public void setUsers(List<ClientUser> users) { this.users = users; }
}
