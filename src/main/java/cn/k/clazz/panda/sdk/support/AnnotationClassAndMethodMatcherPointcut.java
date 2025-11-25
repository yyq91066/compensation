package cn.k.clazz.panda.sdk.support;

import org.springframework.aop.support.StaticMethodMatcherPointcut;
import org.springframework.aop.support.annotation.AnnotationMethodMatcher;
import org.springframework.util.ObjectUtils;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class AnnotationClassAndMethodMatcherPointcut extends StaticMethodMatcherPointcut {

    private AnnotationMethodMatcher methodMatcher;

    public AnnotationClassAndMethodMatcherPointcut(Class<? extends Annotation> annotationType){

        this.methodMatcher = new AnnotationMethodMatcher(annotationType);
        setClassFilter(new AnnotationClassMethodFilter(annotationType));
    }

    @Override
    public boolean matches(Method method, Class<?> targetClass) {
        return getClassFilter().matches(targetClass) || this.methodMatcher.matches(method,targetClass);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnotationClassAndMethodMatcherPointcut)) {
            return false;
        }
        AnnotationClassAndMethodMatcherPointcut that = (AnnotationClassAndMethodMatcherPointcut) other;
        return ObjectUtils.nullSafeEquals(that.methodMatcher, this.methodMatcher);
    }

    @Override
    public int hashCode() {
        int code = 17;
        if (this.methodMatcher != null) {
            code = 37 * code + this.methodMatcher.hashCode();
        }
        return code;
    }

    @Override
    public String toString() {
        return "AnnotationClassAndMethodMatcherPointcut: " +this.methodMatcher;
    }
}
