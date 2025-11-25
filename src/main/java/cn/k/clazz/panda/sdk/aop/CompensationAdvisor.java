package cn.k.clazz.panda.sdk.aop;

import cn.k.clazz.panda.sdk.annotation.Compensation;
import cn.k.clazz.panda.sdk.support.AnnotationClassAndMethodMatcherPointcut;
import org.aopalliance.aop.Advice;
import org.springframework.aop.ClassFilter;
import org.springframework.aop.IntroductionAdvisor;
import org.springframework.aop.Pointcut;
import org.springframework.aop.support.AbstractPointcutAdvisor;
import org.springframework.aop.support.ComposablePointcut;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.InitializingBean;

import java.lang.annotation.Annotation;
import java.util.HashSet;
import java.util.Set;

public class CompensationAdvisor extends AbstractPointcutAdvisor implements IntroductionAdvisor, BeanFactoryAware, InitializingBean {

    private Pointcut pointcut;

    private Advice advice;

    private BeanFactory beanFactory;


    @Override
    public ClassFilter getClassFilter() {
        return this.pointcut.getClassFilter();
    }

    @Override
    public void validateInterfaces() throws IllegalArgumentException {

    }

    @Override
    public Class[] getInterfaces() {
        return new Class[]{CompensationInterface.class};
    }

    @Override
    public Pointcut getPointcut() {
        return this.pointcut;
    }

    @Override
    public Advice getAdvice() {
        return this.advice;
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        this.beanFactory = beanFactory;
    }



    @Override
    public void afterPropertiesSet() throws Exception {

        Set<Class<? extends Annotation>> annotationSet = new HashSet<>();
        annotationSet.add(Compensation.class);
        this.pointcut = buildPointCut(annotationSet);
        this.advice = new AnnotationAdvice();
        if (this.advice instanceof BeanFactoryAware) {
            ((BeanFactoryAware) this.advice).setBeanFactory(this.beanFactory);
        }

    }

    private Pointcut buildPointCut(Set<Class<? extends Annotation>> annotationSet){

        ComposablePointcut composablePointcut = null;
        for (Class<? extends Annotation> annotationType : annotationSet){

            Pointcut pointcut = new AnnotationClassAndMethodMatcherPointcut(annotationType);
            if (composablePointcut == null){
                composablePointcut = new ComposablePointcut(pointcut);
            }else{
                composablePointcut.union(composablePointcut);
            }
        }

        return composablePointcut;
    }

}
