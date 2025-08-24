package com.yanhuan.ai.pojo;

import lombok.Data;

import java.util.Date;

@Data
public class User {

    private Long id;

    private Integer isDelete;

    private Date createTime;

    private String createUser;

    private Date updateTime;

    private String updateUser;

    private String username;

    private String password;

    private String phone;

    private String email;

    private Integer userType;

    private Integer userStatus;
}
