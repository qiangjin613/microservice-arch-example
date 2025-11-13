package cn.qiangjin.bugstack.db.impl;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@Getter
@Setter
@ToString
@Entity
@Table(name = "section_collection")
public class SectionCollection {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    /**
     * 唯一编码
     */
    @Column(name = "i_code")
    private String iCode;

    /**
     * 名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 水对象唯一编码
     */
    @Column(name = "water_object_i_code")
    private String waterObjectICode;

    /**
     * 水对象类型
     */
    @Column(name = "water_object_type")
    private String waterObjectType;

    /**
     * 水工程线建筑物唯一编码
     */
    @Column(name = "wpb_i_code")
    private String wpbICode;

    /**
     * 流道类型 JUXQ(\"矩形渠\"),TIXQ(\"梯形渠\"),UXQ(\"U形渠\"),YUANX(\"圆形管道\"),GONGH(\"拱涵\"),XIANGH(\"箱涵\")
     */
    @Column(name = "runner_type")
    private String runnerType;

    /**
     * 审核状态 PASS(\"审核通过\"),PENDING_APPROVAL(\"待审核\"),REVIEW_FAILED(\"未通过\")
     */
    @Column(name = "review_status")
    private String reviewStatus;

    /**
     * 桩号
     */
    @Column(name = "mileage")
    private Double mileage;

    /**
     * 定向点
     */
    @Column(name = "directional", columnDefinition = "jsonb")
    private String directional;

    /**
     * 定位点
     */
    @Column(name = "positioning", columnDefinition = "jsonb")
    private String positioning;

    /**
     * 断面相关系数 渠深,渠宽,度数,半径,直径
     */
    @Column(name = "coefficient", columnDefinition = "TEXT")
    private String coefficient;

    /**
     * 材质唯一编码
     */
    @Column(name = "material")
    private String material;

    /**
     * 糙率
     */
    @Column(name = "roughness")
    private String roughness;

    /**
     * 比降
     */
    @Column(name = "slope")
    private String slope;

    /**
     * 水深
     */
    @Column(name = "water_depth")
    private String waterDepth;

    /**
     * 流速
     */
    @Column(name = "velocity")
    private String velocity;

    /**
     * 采集人
     */
    @Column(name = "collect_person")
    private String collectPerson;

    /**
     * 采集时间
     */
    @Column(name = "collect_time")
    private Instant collectTime;

    /**
     * 备注
     */
    @Column(name = "remark", columnDefinition = "TEXT")
    private String remark;

    /**
     * 审核通过后的断面唯一编码
     */
    @Column(name = "wps_i_code")
    private String wpsICode;


    /**
     * 河湖断面关键点信息
     */
    @Column(name = "section_point", columnDefinition = "jsonb")
    private String sectionPoint;

    /**
     * 水尺编码
     */
    @Column(name = "gauge_code")
    private String gaugeCode;

    /**
     * 河湖断面关键点（内业点）信息
     */
    @Column(name = "interior_section_point", columnDefinition = "jsonb")
    private String interiorSectionPoint;

    @Column(name = "bim_data", columnDefinition = "jsonb")
    private String bimData;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    /**
     * 数据来源
     */
    @Column(name = "data_sources")
    private String dataSources;

    /**
     * 断面标记
     */
    @Column(name = "section_mark")
    private Boolean sectionMark;

    @Column(name = "marked_pictures", columnDefinition = "jsonb")
    private String markedPictures;

    /**
     * 是否删除
     */
    @Column(name = "deleted_flag")
    private Boolean deletedFlag;

    /**
     * BIM 属性
     */
    @Column(name = "attribute", columnDefinition = "jsonb")
    private String attribute;
}
