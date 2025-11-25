package cn.k.clazz.panda.sdk.support;

import java.util.LinkedList;
import java.util.function.Predicate;

public class ExecutionSelectors<T> {

    private LinkedList<Predicate<T>> selectors;

    public ExecutionSelectors() {
        selectors = new LinkedList<>();
    }

    public void register(Predicate<T> predicate){
        selectors.add(predicate);
    }

    public void execute(T t){

        for (Predicate<T> selector : selectors){
            if (selector.test(t)){
                break;
            }
        }
    }
}
