package com.pdd.be_prjVue.controller;

import com.pdd.be_prjVue.model.User;
import com.pdd.be_prjVue.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class UserGraphQLController {

    private final UserService userService;

    @MutationMapping
    public User register(@Argument String username, @Argument String password) {
        return userService.register(username, password);
    }

    @MutationMapping
    public User login(@Argument String username, @Argument String password) {
        return userService.login(username, password);
    }

    @QueryMapping
    public String hello() {
        return "Hello GraphQL with Spring Boot!";
    }
}
