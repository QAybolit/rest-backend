package example.rest_backend.controller;

import example.rest_backend.domain.LoginInfo;
import example.rest_backend.domain.UserInfo;
import example.rest_backend.exception.InvalidUserNameException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
public class BankController {

    private Map<String, UserInfo> users = Map.of(
            "Dina", UserInfo.builder().userName("Dina").build(),
            "Sasha", UserInfo.builder().userName("Sasha").build(),
            "Misha", UserInfo.builder().userName("Misha").build()
    );

    @PostMapping("user/login")
    public UserInfo doLogin(@RequestBody LoginInfo loginInfo) {
        if (loginInfo.getUserName().equals("Dina")) {
            return UserInfo.builder()
                    .loginDate(new Date())
                    .userName(loginInfo.getUserName())
                    .build();
        } else {
            throw new InvalidUserNameException();
        }
    }

    @GetMapping("user/getAll")
    public List<UserInfo> getAllUsersInfo() {
        return new ArrayList<>(users.values());
    }
}
