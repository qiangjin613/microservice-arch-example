package cn.qiangjin.bugstack.controller;

import cn.qiangjin.bugstack.db.DbService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@RestController
@RequestMapping("/db")
@RequiredArgsConstructor
public class DbController {

    private final DbService dbService;

    @PostMapping("/bath/modifying")
    public void bathModifying(@RequestBody List<String> iCodes) {
        dbService.bathModifying(iCodes);
    }

    @PostMapping("/for-each/modifying")
    public void forEachModifying(@RequestBody List<String> iCodes) {
        dbService.forEachModifying(iCodes);
    }
}
