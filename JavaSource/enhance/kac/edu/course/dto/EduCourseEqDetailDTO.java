package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련과정 설비 상세 dto
 * @author  hyosung
 * @version $Id: EduCourseEqDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduCourseEqDetailDTO extends BaseDTO
{
    /**회사No */
    private String compNo                       ="";
   /** 교육과정ID*/
    private String eduCrsLstId                  ="";
    /** 훈련별설비종류ID */
    private String eduCrsEqId                   ="";
    /** 훈련별설비종류 명 */
    private String eduCrsEqDesc                 ="";
    /** 설비종류Id*/
    private String eqCtgId                      ="";
    /** 설비종류명*/
    private String eqCtgDesc                    ="";
    /** 자격증id */
    private String eduCrsCertId                 ="";
    /** 자격증명 */
    private String eduCrsCertDesc               ="";
    /** 비고 */
    private String remark                       ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduCrsLstId()
    {
        return eduCrsLstId;
    }
    public void setEduCrsLstId(String eduCrsLstId)
    {
        this.eduCrsLstId = eduCrsLstId;
    }
    public String getEduCrsEqId()
    {
        return eduCrsEqId;
    }
    public void setEduCrsEqId(String eduCrsEqId)
    {
        this.eduCrsEqId = eduCrsEqId;
    }
    public String getEduCrsEqDesc()
    {
        return eduCrsEqDesc;
    }
    public void setEduCrsEqDesc(String eduCrsEqDesc)
    {
        this.eduCrsEqDesc = eduCrsEqDesc;
    }
    public String getEqCtgId()
    {
        return eqCtgId;
    }
    public void setEqCtgId(String eqCtgId)
    {
        this.eqCtgId = eqCtgId;
    }
    public String getEqCtgDesc()
    {
        return eqCtgDesc;
    }
    public void setEqCtgDesc(String eqCtgDesc)
    {
        this.eqCtgDesc = eqCtgDesc;
    }
    public String getEduCrsCertId()
    {
        return eduCrsCertId;
    }
    public void setEduCrsCertId(String eduCrsCertId)
    {
        this.eduCrsCertId = eduCrsCertId;
    }
    public String getEduCrsCertDesc()
    {
        return eduCrsCertDesc;
    }
    public void setEduCrsCertDesc(String eduCrsCertDesc)
    {
        this.eduCrsCertDesc = eduCrsCertDesc;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    

}

