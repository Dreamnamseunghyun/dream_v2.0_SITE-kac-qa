package enhance.kac.edu.mng.dept.dto;

import common.bean.BaseDTO;

/**
 * 교육조직관리 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class EduMngDeptDetailDTO extends BaseDTO
{
	/** 회사코드 */
	private String compNo 			= "";
	/** 조직ID */
	private String eduDeptId 		= "";
	/** 조직코드 */
	private String eduDeptNo 		= "";
	/** 조직명 */
	private String description 		= "";
	/** 상위조직Id */
	private String peduDeptId		= "";
	/** 상위조직명 */
	private String peduDeptDesc		= "";
	/** 사용여부 */
	private String isUse 			= "";
	/** 조회순서 */
	private String ordNo 			= "";
	/** 비고*/
    private String remark           = "";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduDeptId()
    {
        return eduDeptId;
    }
    public void setEduDeptId(String eduDeptId)
    {
        this.eduDeptId = eduDeptId;
    }
    public String getEduDeptNo()
    {
        return eduDeptNo;
    }
    public void setEduDeptNo(String eduDeptNo)
    {
        this.eduDeptNo = eduDeptNo;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
   
    public String getPeduDeptId()
    {
        return peduDeptId;
    }
    public void setPeduDeptId(String peduDeptId)
    {
        this.peduDeptId = peduDeptId;
    }
    public String getPeduDeptDesc()
    {
        return peduDeptDesc;
    }
    public void setPeduDeptDesc(String peduDeptDesc)
    {
        this.peduDeptDesc = peduDeptDesc;
    }
    public String getIsUse()
    {
        return isUse;
    }
    public void setIsUse(String isUse)
    {
        this.isUse = isUse;
    }
    public String getOrdNo()
    {
        return ordNo;
    }
    public void setOrdNo(String ordNo)
    {
        this.ordNo = ordNo;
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
