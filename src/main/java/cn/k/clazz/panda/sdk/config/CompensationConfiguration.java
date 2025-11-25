package cn.k.clazz.panda.sdk.config;


import cn.k.clazz.panda.sdk.aop.CompensationAdvisor;
import cn.k.clazz.panda.sdk.support.ApplicationContextHolder;
import cn.k.clazz.panda.sdk.support.CompensationPostProcessor;
import cn.k.clazz.panda.sdk.support.EnvironmentHolder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.core.annotation.Order;


@Configuration
@Order(Integer.MIN_VALUE)
public class CompensationConfiguration {

    @Bean
    public ApplicationContextHolder applicationContextHolder(){
        return new ApplicationContextHolder();
    }

    @Bean
    public EnvironmentHolder environmentHolder(){
        return new EnvironmentHolder();
    }

    @Bean
    public CompensationAdvisor advisor(){
        return new CompensationAdvisor();
    }

    @Bean
    @DependsOn({"applicationContextHolder","environmentHolder"})
    public CompensationPostProcessor compensationPostProcessor(){
        return new CompensationPostProcessor();
    }

}
