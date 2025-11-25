package cn.k.clazz.panda.sdk.support;

import cn.k.clazz.panda.sdk.api.Action;
import cn.k.clazz.panda.sdk.api.CompensationSend;
import cn.k.clazz.panda.sdk.dto.CompensationEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class SendDataAction  implements Action<CompensationEntity> {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void doAction(CompensationEntity entity) {

        ExecutionSelectors executionSelectors = new ExecutionSelectors<CompensationEntity>();
        executionSelectors.register(data -> {

            try {
                CompensationSend compensationSend = DubboUtil.getReference(CompensationSend.class);
                compensationSend.sendData(entity);
            }catch (Exception e){
                logger.error("[补偿组件]-rpc发送补偿数据失败，错误原因:",e);
                return false;
            }
            return true;
        });
        executionSelectors.register(data -> {
            logger.warn("[补偿组件]-补偿数据未成功发送，数据信息:"+entity);
            return true;
        });
        executionSelectors.execute(entity);
    }
}
