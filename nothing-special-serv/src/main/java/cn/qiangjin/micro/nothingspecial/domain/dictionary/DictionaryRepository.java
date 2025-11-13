package cn.qiangjin.micro.nothingspecial.domain.dictionary;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 字典数据仓库
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public interface DictionaryRepository extends JpaRepository<Dictionary, Long> {


}
