package enhance.kac.edu.mng.dept.dto;

import common.bean.BaseDTO;

/**
 * 교육조직관리 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduMngDeptCommonDTO extends BaseDTO
{
	
	/** 회사코드 */
	private String compNo                      = "";
	/** 교육부서Id */
	private String eduDeptId                   = "";
	
	/** Filter-조직코드 */
	private String filterCompNo 		       = "";
	/** 필터 조직코드 */
	private String filterEduDeptNo             = "";
	/** 필터ID*/
	private String filterEduDeptId             ="";
	/** 필터 조직명 */
	private String filterDescription 	       = "";
	/** 사용여부 */
	private String isUse                       = "";
	private String filterIsUseDesc             = "";
	/** 상위조직코드 */
	private String filterPeduDeptId            = "";
	private String filterPeduDeptDesc          = "";
	/** 생성시 detail에 넘길 부서id */
	private String detailPeduDeptId            = "";
	/** 생성시 detail에 넘길 부서명 */
	private String detailPeduDeptDesc          = "";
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
    public String getFilterCompNo()
    {
        return filterCompNo;
    }
    
    public String getFilterEduDeptId()
    {
        return filterEduDeptId;
    }
    public void setFilterEduDeptId(String filterEduDeptId)
    {
        this.filterEduDeptId = filterEduDeptId;
    }
    public void setFilterCompNo(String filterCompNo)
    {
        this.filterCompNo = filterCompNo;
    }
    public String getFilterEduDeptNo()
    {
        return filterEduDeptNo;
    }
    public void setFilterEduDeptNo(String filterEduDeptNo)
    {
        this.filterEduDeptNo = filterEduDeptNo;
    }
    public String getFilterDescription()
    {
        return filterDescription;
    }
    public void setFilterDescription(String filterDescription)
    {
        this.filterDescription = filterDescription;
    }
   
    public String getIsUse()
    {
        return isUse;
    }
    public void setIsUse(String isUse)
    {
        this.isUse = isUse;
    }
    public String getFilterIsUseDesc()
    {
        return filterIsUseDesc;
    }
    public void setFilterIsUseDesc(String filterIsUseDesc)
    {
        this.filterIsUseDesc = filterIsUseDesc;
    }
    public String getFilterPeduDeptId()
    {
        return filterPeduDeptId;
    }
    public void setFilterPeduDeptId(String filterPeduDeptId)
    {
        this.filterPeduDeptId = filterPeduDeptId;
    }
    public String getFilterPeduDeptDesc()
    {
        return filterPeduDeptDesc;
    }
    public void setFilterPeduDeptDesc(String filterPeduDeptDesc)
    {
        this.filterPeduDeptDesc = filterPeduDeptDesc;
    }
    public String getDetailPeduDeptId()
    {
        return detailPeduDeptId;
    }
    public void setDetailPeduDeptId(String detailPeduDeptId)
    {
        this.detailPeduDeptId = detailPeduDeptId;
    }
    public String getDetailPeduDeptDesc()
    {
        return detailPeduDeptDesc;
    }
    public void setDetailPeduDeptDesc(String detailPeduDeptDesc)
    {
        this.detailPeduDeptDesc = detailPeduDeptDesc;
    }
   
}
