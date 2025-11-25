package cn.k.clazz.panda.sdk.support;

import cn.k.clazz.panda.sdk.annotation.WithExceptionInfo;
import cn.k.clazz.panda.sdk.api.Policy;
import org.springframework.util.ConcurrentReferenceHashMap;

public class BasedExceptionPolicy implements Policy {

    private WithExceptionInfo exceptionInfo;

    private Throwable target;

    public BasedExceptionPolicy(WithExceptionInfo exceptionInfo,Throwable target) {
        this.exceptionInfo = exceptionInfo;
        this.target = target;
    }

    @Override
    public Boolean match() {

        if (!exceptionInfo.getOpen() || target == null){
            return false;
        }

        Class<? extends Throwable>[] includes = exceptionInfo.getValue();
        if (includes == null){
            includes = exceptionInfo.getIncludes();
        }
        Class<? extends Throwable>[] excludes = exceptionInfo.getExcludes();
        if (includes.length == 0 && excludes.length == 0){
            return true;
        }
        ConcurrentReferenceHashMap<Class<? extends Throwable>,Boolean> cache = exceptionInfo.getCache();
        Class<? extends Throwable> targetClass = target.getClass();
        if (cache.containsKey(targetClass)){
            return cache.get(targetClass);
        }
        for (Class<? extends Throwable> include : includes){
            cache.putIfAbsent(include,true);
        }
        for (Class<? extends Throwable> exclude: excludes){
            cache.put(exclude,false);
        }
        if (cache.containsKey(targetClass)){
            return cache.get(targetClass);
        }
        Boolean result = null;
        for (Class<?> clazz = targetClass; !clazz.equals(Object.class) && result == null; clazz=clazz.getSuperclass()){
            result = cache.get(clazz);
        }
        if (result != null){
            return result;
        }
        for (Class<?> clazz = targetClass; !clazz.equals(Object.class) && result == null; clazz = clazz.getSuperclass()){
            for (Class<?> interClazz : clazz.getInterfaces()){
                result = cache.get(interClazz);
                if (result != null){
                    return result;
                }
            }
        }

        return false;

    }
}
