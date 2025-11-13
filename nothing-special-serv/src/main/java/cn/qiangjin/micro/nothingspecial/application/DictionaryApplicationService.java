package cn.qiangjin.micro.nothingspecial.application;

import cn.qiangjin.micro.nothingspecial.domain.dictionary.Dictionary;
import cn.qiangjin.micro.nothingspecial.domain.dictionary.DictionaryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 字典服务
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DictionaryApplicationService {

    private final DictionaryRepository dictionaryRepository;

    public void bathSave(List<Dictionary> dictionaries) {
        dictionaryRepository.saveAll(dictionaries);
    }

    public List<Dictionary> getDictionary() {
        return dictionaryRepository.findAll();
    }
}
