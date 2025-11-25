package cn.k.clazz.panda.sdk.support;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;


public class EnvironmentHolder implements EnvironmentAware, DisposableBean {

    private static  Environment environment = null;

    @Override
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }

    public static String getPropertyValue(String propertyKey){

        if (environment != null){
            return environment.getProperty(propertyKey);
        }
        return null;
    }

    public static String getPropertyValue(String propertyKey,String defaultValue){

        return getPropertyValue(propertyKey) == null ? defaultValue : getPropertyValue(propertyKey);
    }



    @Override
    public void destroy() throws Exception {

        if (environment != null){
            environment = null;
        }
    }
}
