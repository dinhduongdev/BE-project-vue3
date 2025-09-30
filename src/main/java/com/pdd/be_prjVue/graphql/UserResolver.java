//package com.pdd.be_prjVue.graphql;
//
//import com.pdd.be_prjVue.model.User;
//import com.pdd.be_prjVue.service.UserService;
//import graphql.kickstart.tools.GraphQLMutationResolver;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//@Component
//public class UserResolver implements GraphQLMutationResolver {
//    @Autowired
//    private UserService userService;
//
//    public User register(String username, String password) {
//        return userService.register(username, password);
//    }
//
//    public User login(String username, String password) {
//        return userService.login(username, password);
//    }
//}