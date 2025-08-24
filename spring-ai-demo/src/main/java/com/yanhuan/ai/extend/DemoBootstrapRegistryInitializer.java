package com.yanhuan.ai.extend;


import com.yanhuan.ai.bean.MyBean;
import org.springframework.boot.BootstrapRegistry;
import org.springframework.boot.BootstrapRegistryInitializer;

/**
 * 扩展点1：BootstrapRegistryInitializer
 * 早期初始化扩展点，主要用于在应用上下文（ApplicationContext）创建之前执行自定义逻辑或注册对象。
 * 在SpringApplication run方法执行到prepareContext的时候会执行bootstrapContext.close(context);
 * 从而执行close listener中的逻辑
 */
public class DemoBootstrapRegistryInitializer implements BootstrapRegistryInitializer {


    @Override
    public void initialize(BootstrapRegistry registry) {
        System.out.println(registry);
        registry.register(MyBean.class, context -> new MyBean("harvey"));
        registry.addCloseListener(new DemoApplicationClosedListener());
    }

}
