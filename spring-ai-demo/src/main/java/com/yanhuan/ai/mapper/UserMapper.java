package com.yanhuan.ai.mapper;

import com.yanhuan.ai.pojo.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {

    User getUserById(Long id);

}
