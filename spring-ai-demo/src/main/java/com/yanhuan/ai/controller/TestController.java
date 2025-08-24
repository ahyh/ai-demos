package com.yanhuan.ai.controller;

import com.yanhuan.ai.bean.MyBean;
import com.yanhuan.ai.util.SpringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class TestController {

    @GetMapping("test/mybean")
    public Object test() {
        Object bean = SpringUtils.getBean(MyBean.class);
        return bean;
    }
}
