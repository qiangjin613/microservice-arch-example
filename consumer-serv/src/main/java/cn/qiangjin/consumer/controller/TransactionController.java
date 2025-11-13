package cn.qiangjin.consumer.controller;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 事务控制器：
 *
 * 1、长事务；
 * 2、大事务；
 * 3、分布式事务（Seata、MQ 方案）
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@RestController
@RequestMapping("/tx")
public class TransactionController {



}
