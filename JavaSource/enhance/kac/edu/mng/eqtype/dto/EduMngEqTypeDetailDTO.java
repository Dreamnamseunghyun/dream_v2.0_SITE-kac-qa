package enhance.kac.edu.mng.eqtype.dto;

import common.bean.BaseDTO;

public class EduMngEqTypeDetailDTO extends BaseDTO
{
    /** ID */
    private String eduEqTypeId      = "";
    /** 교육시설구분번호 */
    private String eduEqTypeNo      = "";
    /** 교육시설구분명 */
    private String eduEqTypeDesc    = "";
    /** 사용여부 */
    private String isUse            = "";
    /** 비고 */
    private String remark           = "";
    /** 교관시설구분명칭 */
    private String printDesc        = "";
    
    public String getEduEqTypeId()
    {
        return eduEqTypeId;
    }
    public void setEduEqTypeId(String eduEqTypeId)
    {
        this.eduEqTypeId = eduEqTypeId;
    }
    public String getEduEqTypeNo()
    {
        return eduEqTypeNo;
    }
    public void setEduEqTypeNo(String eduEqTypeNo)
    {
        this.eduEqTypeNo = eduEqTypeNo;
    }
    public String getEduEqTypeDesc()
    {
        return eduEqTypeDesc;
    }
    public void setEduEqTypeDesc(String eduEqTypeDesc)
    {
        this.eduEqTypeDesc = eduEqTypeDesc;
    }
    public String getIsUse()
    {
        return isUse;
    }
    public void setIsUse(String isUse)
    {
        this.isUse = isUse;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getPrintDesc()
    {
        return printDesc;
    }
    public void setPrintDesc(String printDesc)
    {
        this.printDesc = printDesc;
    }
}
