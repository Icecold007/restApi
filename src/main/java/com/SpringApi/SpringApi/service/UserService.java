package com.SpringApi.SpringApi.service;

import com.SpringApi.SpringApi.api.model.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class UserService {

  private List<User> userList;

  public UserService() {
    userList = new ArrayList<>();

    User user1 = new User(1, "Ida", 32, "ida@gmail.com");
    User user2 = new User(2, "Hans", 26, "hans@gmail.com");
    User user3 = new User(3, "Lars", 45, "lars@gamil.com");
    User user4 = new User(4, "Ben", 32, "ben@gamil.com");
    User user5 = new User(5, "Eva", 59, "eva@gmail.com");

    userList.addAll(Arrays.asList(user1, user2, user3, user4, user5));
  }

  public Optional<User> getUser(Integer id) {
    Optional option = Optional.empty();
    Optional<User> optional = java.util.Optional.empty();
    for (User user : userList) {
      if (id == user.getId()) {
        optional = Optional.of(user);
        return optional;
      }
    }
    return optional;
  }
}
