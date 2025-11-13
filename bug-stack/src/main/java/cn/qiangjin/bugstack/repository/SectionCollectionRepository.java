package cn.qiangjin.bugstack.repository;

import cn.qiangjin.bugstack.db.impl.SectionCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Repository
public interface SectionCollectionRepository extends JpaRepository<SectionCollection, Long> {

    List<SectionCollection> findByiCodeIn(Collection<String> iCodes);
}
