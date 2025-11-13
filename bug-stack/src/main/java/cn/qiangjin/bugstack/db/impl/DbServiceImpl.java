package cn.qiangjin.bugstack.db.impl;

import cn.qiangjin.bugstack.db.DbService;
import cn.qiangjin.bugstack.repository.SectionCollectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Service
@RequiredArgsConstructor
public class DbServiceImpl implements DbService {

    private final SectionCollectionRepository sectionCollectionRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void bathModifying(List<String> iCodes) {
        List<SectionCollection> sections = sectionCollectionRepository.findByiCodeIn(iCodes);
        sections.forEach(item -> item.setDeletedFlag(Boolean.TRUE));
        sectionCollectionRepository.saveAll(sections);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void forEachModifying(List<String> iCodes) {
        sectionCollectionRepository.findByiCodeIn(iCodes).forEach(item -> {
            item.setDeletedFlag(Boolean.TRUE);
            sectionCollectionRepository.save(item);
        });
    }
}
