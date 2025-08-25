package com.nanawally.WebService_Uppgifter_Lektion_4.controller;

import com.nanawally.WebService_Uppgifter_Lektion_4.model.CustomUser;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class CustomUserController {

    List<CustomUser> userList = new ArrayList<>(
            List.of(
                    new CustomUser(0, "anna", "123", true),
                    new CustomUser(1, "emil", "321", true),
                    new CustomUser(2, "sofia", "456", true)
            )
    );

    @GetMapping("/")
    public List<CustomUser> userList() {
        return userList;
    }

    @GetMapping ("/{username}")
    public CustomUser findUser(@PathVariable("username") String username) {
        return new CustomUser(0, username, "123", true);
    }

    @DeleteMapping ("/{username}")
    public CustomUser deleteUser(@PathVariable("username") String username) {
        CustomUser deletedUser;

        for (int i = 0; i < userList.size(); i++) {
            if (Objects.equals(userList.get(i).username(), username)) {
                deletedUser = userList.get(i);
                userList.remove(deletedUser);

                return deletedUser;
            }
        }
        return null;
    }

}
