package enhance.kac.edu.trplan.job.dto;

import common.bean.BaseDTO;

/**
 * 직무교육훈련 교관 Detail DTO
 * @author  user
 * @version $Id: $
 * @since   1.0
 *
 */
public class EduTrplanJobTchDetailDTO extends BaseDTO
{
	/** 직무교육훈련 교과목 ID */
    private String eduSpecialTchId      = "";
    /** 직무교육훈련 ID */
    private String eduSpecialId         = "";
    /** 교관 ID */
    private String eduTchId             = "";
    /** 교관명 */
    private String eduTchDesc           = "";
    /** 비고 */
    private String remark               = "";
    /** 교관사번 ID*/
    private String eduTchEmpId          = "";
    /** 교관부서 ID*/
    private String eduTchDeptDesc       = "";
    
    public String getEduSpecialTchId()
    {
        return eduSpecialTchId;
    }
    public void setEduSpecialTchId(String eduSpecialTchId)
    {
        this.eduSpecialTchId = eduSpecialTchId;
    }
    public String getEduSpecialId()
    {
        return eduSpecialId;
    }
    public void setEduSpecialId(String eduSpecialId)
    {
        this.eduSpecialId = eduSpecialId;
    }
    public String getEduTchId()
    {
        return eduTchId;
    }
    public void setEduTchId(String eduTchId)
    {
        this.eduTchId = eduTchId;
    }
    public String getEduTchDesc()
    {
        return eduTchDesc;
    }
    public void setEduTchDesc(String eduTchDesc)
    {
        this.eduTchDesc = eduTchDesc;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getEduTchEmpId()
    {
        return eduTchEmpId;
    }
    public void setEduTchEmpId(String eduTchEmpId)
    {
        this.eduTchEmpId = eduTchEmpId;
    }
    public String getEduTchDeptDesc()
    {
        return eduTchDeptDesc;
    }
    public void setEduTchDeptDesc(String eduTchDeptDesc)
    {
        this.eduTchDeptDesc = eduTchDeptDesc;
    }
}
