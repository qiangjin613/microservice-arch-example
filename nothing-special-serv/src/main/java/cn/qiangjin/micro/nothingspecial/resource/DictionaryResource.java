package cn.qiangjin.micro.nothingspecial.resource;

import cn.qiangjin.micro.nothingspecial.application.DictionaryApplicationService;
import cn.qiangjin.micro.nothingspecial.domain.dictionary.Dictionary;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@RestController
@RequestMapping("/dictionary")
@RequiredArgsConstructor
public class DictionaryResource {

    private final DictionaryApplicationService dictionaryService;

    @PostMapping
    public void bathSave(@RequestBody List<Dictionary> dictionaries) {
        dictionaryService.bathSave(dictionaries);
    }

    @GetMapping
    public List<Dictionary> getDictionary() {
        return dictionaryService.getDictionary();
    }
}
