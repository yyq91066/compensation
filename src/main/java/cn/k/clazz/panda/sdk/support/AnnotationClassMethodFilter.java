package cn.k.clazz.panda.sdk.support;

import org.springframework.aop.support.annotation.AnnotationClassFilter;

import java.lang.annotation.Annotation;

public class AnnotationClassMethodFilter extends AnnotationClassFilter {

    private AnnotationMethodCheckInClassResolver resolver;

    public AnnotationClassMethodFilter(Class<? extends Annotation> annotationType) {
        super(annotationType);
        resolver = new AnnotationMethodCheckInClassResolver(annotationType);
    }

    @Override
    public boolean matches(Class<?> clazz) {
        return resolver.hasAnnotationMethod(clazz);
    }
}
