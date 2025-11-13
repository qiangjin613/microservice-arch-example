package cn.qiangjin.commons.util;

import com.relops.snowflake.Snowflake;

/**
 * 基于 Snowflake <a href="https://github.com/twitter-archive/snowflake">官方版本</a>的
 * Java 的<a href="https://github.com/relops/snowflake">参考实现</a>
 *
 * @see <a href="https://github.com/baidu/uid-generator/blob/master/README.zh_cn.md">百度的分布式 ID 实现</a>
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public final class IdUtils {

    /** 机器 ID，最大 1024 */
    private static final int Work_ID = 1;

    private static final Snowflake snowflake = new Snowflake(Work_ID);

    private IdUtils() {}

    public static long next() {
        return snowflake.next();
    }
}
