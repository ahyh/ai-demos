package com.yanhuan.ai.listener;

import com.yanhuan.ai.util.SpringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

/**
 * 初始化SpringUtil
 *
 * @author yanhuan
 */
@Component
public class SpringUtilInitializeListener implements ApplicationListener<ContextRefreshedEvent>, Ordered {

    private static final Logger logger = LoggerFactory.getLogger(SpringUtilInitializeListener.class);

    @Override
    public void onApplicationEvent(ContextRefreshedEvent contextRefreshedEvent) {
        if (contextRefreshedEvent.getApplicationContext().getParent() == null) {
            try {
                if (!SpringUtils.isApplicationContextLoaded()) {
                    SpringUtils.setApplicationContext(contextRefreshedEvent.getApplicationContext());
                }
            } catch (Exception e) {
                logger.error("SpringUtilInitializeListener onApplicationEvent failed.", e);
                throw new RuntimeException("SpringUtilInitializeListener onApplicationEvent failed.");
            }
        }
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
