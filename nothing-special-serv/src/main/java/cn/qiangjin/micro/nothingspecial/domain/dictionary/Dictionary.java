package cn.qiangjin.micro.nothingspecial.domain.dictionary;

import cn.qiangjin.micro.nothingspecial.domain.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Getter
@Setter
@Entity
public class Dictionary extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 8730120546673218919L;

    private String word;

    /**
     * 名词 n.
     */
    private String noun;

    private String verb;

    private String adjective;

    private String adverb;

    private String conjunction;

    private String preposition;

    private String pronoun;

    private String numeral;

    private String article;

    private String interjection;

    private String tag;
}
