package com.yanhuan.ai.extend;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

import java.util.Map;

/**
 * 扩展点2： ApplicationContextInitializer
 * 这个方法允许在ApplicationContext被刷新（即调用refresh()方法）之前对其进行自定义的初始化操作。
 * 总结一下，ApplicationContextInitializer的作用是在Spring的ApplicationContext被刷新之前，
 * 提供一个自定义初始化的机会，允许开发者对上下文进行配置或修改，适用于需要在容器初始化早期进行干预的场景。
 *
 *
 */
public class DemoApplicationContextInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    /**
     * 加特定的配置
     * @param applicationContext the application to configure
     */
    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        ConfigurableEnvironment env = applicationContext.getEnvironment();
        env.getPropertySources().addFirst(new MapPropertySource("customProps", Map.of("my.key", "Yan-Test")));
    }

}
