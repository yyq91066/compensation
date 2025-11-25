package cn.k.clazz.panda.sdk.support;

import java.util.Stack;

public class CallBackContext {

    private static ThreadLocal<Stack<Boolean>> threadLocal = ThreadLocal.withInitial(()->{
        Stack<Boolean> stack = new Stack<>();
        return stack;
    });


    public static Boolean get(){
        Stack<Boolean> stack = threadLocal.get();
        if (stack.size() == 0){
            return null;
        }
        return stack.peek();
    }

    public static void add(Boolean tag){
        threadLocal.get().add(tag);
    }

    public static void pop(){
        Stack<Boolean> stack = threadLocal.get();
        if (stack.size() == 0){
            return;
        }
        stack.pop();
    }
}
