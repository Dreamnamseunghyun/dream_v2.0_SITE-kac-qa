package enhance.kac.edu.mng.tch.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교관관리 상세 dto
 * @author  hyosung
 * @version $Id: EduMngTchInfoDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduMngTchInfoDetailDTO extends BaseDTO
{
    /** 교관이력 ID */
    private String eduTchHistId             = "";
    /** 교관 ID */
    private String eduTchId                 = "";
    /** 설비종류 */
    private String eqCtgId                  = "";
    /** 설비종류명 */
    private String eqCtgDesc                = "";
    /** 근무시작일 */
    private String startDate                = "";
    /** 근무종료일 */
    private String endDate                  = "";
    /** 근무처 */
    private String eduTchHistDesc           = "";
    /** 비고*/
    private String remark                   = "";
    
    public String getEduTchHistId()
    {
        return eduTchHistId;
    }
    public void setEduTchHistId(String eduTchHistId)
    {
        this.eduTchHistId = eduTchHistId;
    }
    public String getEduTchId()
    {
        return eduTchId;
    }
    public void setEduTchId(String eduTchId)
    {
        this.eduTchId = eduTchId;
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
    public String getStartDate()
    {
        return startDate;
    }
    public void setStartDate(String startDate)
    {
        this.startDate = CommonUtil.convertDate(startDate);
    }
    public String getEndDate()
    {
        return endDate;
    }
    public void setEndDate(String endDate)
    {
        this.endDate = CommonUtil.convertDate(endDate);
    }
    public String getEduTchHistDesc()
    {
        return eduTchHistDesc;
    }
    public void setEduTchHistDesc(String eduTchHistDesc)
    {
        this.eduTchHistDesc = eduTchHistDesc;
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

