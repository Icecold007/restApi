package com.SpringApi.SpringApi.api.controller;

import com.SpringApi.SpringApi.api.model.User;
import com.SpringApi.SpringApi.service.UserService;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

  private UserService UserService;

  @Autowired
  public UserController(UserService userService) {
    this.UserService = userService;
  }

  @GetMapping("/user")
  public User getUser(@RequestParam Integer id) {
    Optional user = UserService.getUser(id);
    if (user.isPresent()) {
      return (User) user.get();
    }
    return null;
  }
}
