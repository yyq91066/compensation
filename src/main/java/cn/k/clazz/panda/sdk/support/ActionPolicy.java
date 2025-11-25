package cn.k.clazz.panda.sdk.support;

import cn.k.clazz.panda.sdk.api.Action;
import cn.k.clazz.panda.sdk.api.Policy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class ActionPolicy<T> {

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    private Action<T> action;

    private List<Policy> policies;

    public ActionPolicy(Action action, List<Policy> policies) {
        this.action = action;
        this.policies = policies;
    }

    public void matchOneOfPolicies(T t){

        for (Policy policy : policies){
            if (policy.match()){
                action.doAction(t);
                break;
            }
        }
    }



}
