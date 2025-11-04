package example.rest_backend.domain;

import lombok.Data;

import java.util.Date;

@Data
public class UserInfo {

    private Date loginDate;
    private String userName;
}
