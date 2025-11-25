package cn.k.clazz.panda.sdk.support;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

public class ApplicationContextHolder implements ApplicationContextAware, DisposableBean {

    private static ApplicationContext applicationContext = null;

    @Override
    public void destroy() throws Exception {
        applicationContext = null;
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        ApplicationContextHolder.applicationContext = applicationContext;
    }

    public static <T> T getBean(Class<T> classType){
        return ApplicationContextHolder.applicationContext.getBean(classType);
    }

    public static <T> T getBean(Class<T> classType,Object... args){
        return ApplicationContextHolder.applicationContext.getBean(classType,args);
    }
}
