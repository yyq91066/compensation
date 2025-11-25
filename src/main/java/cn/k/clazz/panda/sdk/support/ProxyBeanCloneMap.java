package cn.k.clazz.panda.sdk.support;


import java.util.concurrent.CopyOnWriteArrayList;

public class ProxyBeanCloneMap {

    private static CopyOnWriteArrayList<Object> list = new CopyOnWriteArrayList<>();

    public static void add(Object obj){
        list.add(obj);
    }

    public static Boolean isExist(Object obj){
        for (Object o : list){
            if (o == obj)return true;
        }
        return false;
    }
}
