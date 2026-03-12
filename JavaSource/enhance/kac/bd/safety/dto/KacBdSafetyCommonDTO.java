package enhance.kac.bd.safety.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 안전컨설팅 목록 dto
 * @author  hyosung
 * @version $Id: KacBdSafetyCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class KacBdSafetyCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                  ="";
    /** 안전컨설팅Id */
    private String safeConsltId            ="";
    /** 검색- 제목    */
    private String filterDescription       ="";
    /** 검색- 부서   */
    private String filterDeptId            ="";
    /** 검색- 부서명*/
    private String filterDeptName          ="";
    /** 검색- 수행자*/
    private String filterAttempId          ="";
    /** 검색- 수행자명*/
    private String filterAttempName        ="";
    /** 검색- 시작일*/
    private String filterStartDate         ="";
    /** 검색- 종료일*/
    private String filterEndDate           ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    
    public String getSafeConsltId()
    {
        return safeConsltId;
    }
    public void setSafeConsltId(String safeConsltId)
    {
        this.safeConsltId = safeConsltId;
    }
    public String getFilterDescription()
    {
        return filterDescription;
    }
    public void setFilterDescription(String filterDescription)
    {
        this.filterDescription = filterDescription;
    }
    public String getFilterDeptId()
    {
        return filterDeptId;
    }
    public void setFilterDeptId(String filterDeptId)
    {
        this.filterDeptId = filterDeptId;
    }
    public String getFilterDeptName()
    {
        return filterDeptName;
    }
    public void setFilterDeptName(String filterDeptName)
    {
        this.filterDeptName = filterDeptName;
    }
    public String getFilterAttempId()
    {
        return filterAttempId;
    }
    public void setFilterAttempId(String filterAttempId)
    {
        this.filterAttempId = filterAttempId;
    }
    public String getFilterAttempName()
    {
        return filterAttempName;
    }
    public void setFilterAttempName(String filterAttempName)
    {
        this.filterAttempName = filterAttempName;
    }
    public String getFilterStartDate()
    {
        return filterStartDate;
    }
    public void setFilterStartDate(String filterStartDate)
    {
        this.filterStartDate = CommonUtil.convertDate(filterStartDate);
    }
    public String getFilterEndDate()
    {
        return filterEndDate;
    }
    public void setFilterEndDate(String filterEndDate)
    {
        this.filterEndDate = CommonUtil.convertDate(filterEndDate);
    }

    
}