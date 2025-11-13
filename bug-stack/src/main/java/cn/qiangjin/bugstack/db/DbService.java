package cn.qiangjin.bugstack.db;

import java.util.List;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public interface DbService {

    /**
     * 使用 saveAll 批量操作
     * @param iCodes
     */
    void bathModifying(List<String> iCodes);

    /**
     * 使用 save 操作
     * @param iCodes
     */
    void forEachModifying(List<String> iCodes);

    /**
     * 使用 saveAll 批量操作
     * @param iCodes
     */
//    void bathInsert(List<String> iCodes);
//
//    /**
//     * 使用 save 操作
//     * @param iCodes
//     */
//    void forEachInsert(List<String> iCodes);

}
