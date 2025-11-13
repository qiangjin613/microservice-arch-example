package cn.qiangjin.bugstack.service;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public interface ThreadService {

    /**
     * 产生可被 jstat 等工具直接检测到的 “死锁” 方法
     */
    void deadlock();
}
