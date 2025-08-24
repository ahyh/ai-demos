package com.yanhuan.ai.extend;

import com.yanhuan.ai.bean.MyBean;
import org.springframework.boot.BootstrapContext;
import org.springframework.boot.BootstrapContextClosedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.ConfigurableApplicationContext;

public class DemoApplicationClosedListener implements ApplicationListener<BootstrapContextClosedEvent> {

    /**
     * 此处就可以将BootstrapContext中的Bean设置到ApplicationContext中
     * @param event
     */
    @Override
    public void onApplicationEvent(BootstrapContextClosedEvent event) {
        ConfigurableApplicationContext applicationContext = event.getApplicationContext();

        BootstrapContext bootstrapContext = event.getBootstrapContext();

        MyBean myBean = bootstrapContext.get(MyBean.class);
        System.out.println(myBean);

        boolean active = applicationContext.isActive();
        System.out.println("BootstrapContextClosedEvent");
    }
}
