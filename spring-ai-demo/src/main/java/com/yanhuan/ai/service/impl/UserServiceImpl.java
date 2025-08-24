package com.yanhuan.ai.service.impl;

import com.yanhuan.ai.mapper.UserMapper;
import com.yanhuan.ai.pojo.User;
import com.yanhuan.ai.service.UserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    @Override
    public User getUserById(Long id) {
        return userMapper.getUserById(id);
    }
}
