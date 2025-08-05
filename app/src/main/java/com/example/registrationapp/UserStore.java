package com.example.registrationapp;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Objects;

public class UserStore {
    private ArrayList<User> users;
    private static UserStore userStore;

    private UserStore(ArrayList<User> users) {
        this.users = users;
    }

    public static UserStore getInstance() {
        if(userStore==null) {
            userStore=new UserStore(new ArrayList<User>());
        }
        return userStore;
    }

    @Nullable
    public User getUser(String username) {
        User user=null;
        for(User u:this.users) {
            if(Objects.equals(u.username, username)) {
                user=u;
                break;
            }
        }
        return user;
    }

    public void addUser(User user) {
        this.users.add(user);
    }
}
