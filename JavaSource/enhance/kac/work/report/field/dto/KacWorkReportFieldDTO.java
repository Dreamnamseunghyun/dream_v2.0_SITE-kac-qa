package enhance.kac.work.report.field.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 근무보고(현장) DTO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacWorkReportFieldDTO extends BaseDTO
{
    /* Key Id */
    private String wrkRptFieldId        = "";
    private String notWrkRptFieldId     = "";
    
    /* FILTER 현장명 */
    private String filterEqLocId        = "";
    private String filterEqLocDesc      = "";
    
    /* FILTER 근무일자 */
    private String filterFromWorkDate   = "";
    private String filterToWorkDate     = "";
    
    /* FILTER 근무형태 */
    private String filterWorkType       = "";
    private String filterWorkTypeDesc   = "";
    
    
    /* 현장명 */
    private String eqLocId              = "";
    private String eqLocDesc            = "";
    
    /* 근무일자 */
    private String workDate             = "";
    
    /* 근무형태 */
    private String workType             = "";
    private String workTypeDesc         = "";
    
    /* 보고자 */
    private String empId                = "";
    private String empName              = "";
    
    /* 근무인원(명) */
    private String empCnt               = "";
    
    /* 최종수정일자 */
    private String updDateTime          = "";
    
    /* 비고 */
    private String remark               = "";

    public String getNotWrkRptFieldId()
    {
        return notWrkRptFieldId;
    }

    public void setNotWrkRptFieldId(String notWrkRptFieldId)
    {
        this.notWrkRptFieldId = notWrkRptFieldId;
    }

    public String getWrkRptFieldId()
    {
        return wrkRptFieldId;
    }

    public void setWrkRptFieldId(String wrkRptFieldId)
    {
        this.wrkRptFieldId = wrkRptFieldId;
    }

    public String getFilterEqLocId()
    {
        return filterEqLocId;
    }

    public void setFilterEqLocId(String filterEqLocId)
    {
        this.filterEqLocId = filterEqLocId;
    }

    public String getFilterEqLocDesc()
    {
        return filterEqLocDesc;
    }

    public void setFilterEqLocDesc(String filterEqLocDesc)
    {
        this.filterEqLocDesc = filterEqLocDesc;
    }

    public String getFilterFromWorkDate()
    {
        return filterFromWorkDate;
    }

    public void setFilterFromWorkDate(String filterFromWorkDate)
    {
        this.filterFromWorkDate = CommonUtil.convertDate(filterFromWorkDate);
    }

    public String getFilterToWorkDate()
    {
        return filterToWorkDate;
    }

    public void setFilterToWorkDate(String filterToWorkDate)
    {
        this.filterToWorkDate = CommonUtil.convertDate(filterToWorkDate);
    }

    public String getFilterWorkType()
    {
        return filterWorkType;
    }

    public void setFilterWorkType(String filterWorkType)
    {
        this.filterWorkType = filterWorkType;
    }

    public String getFilterWorkTypeDesc()
    {
        return filterWorkTypeDesc;
    }

    public void setFilterWorkTypeDesc(String filterWorkTypeDesc)
    {
        this.filterWorkTypeDesc = filterWorkTypeDesc;
    }

    public String getEqLocId()
    {
        return eqLocId;
    }

    public void setEqLocId(String eqLocId)
    {
        this.eqLocId = eqLocId;
    }

    public String getEqLocDesc()
    {
        return eqLocDesc;
    }

    public void setEqLocDesc(String eqLocDesc)
    {
        this.eqLocDesc = eqLocDesc;
    }

    public String getWorkDate()
    {
        return workDate;
    }

    public void setWorkDate(String workDate)
    {
        this.workDate = CommonUtil.convertDate(workDate);
    }

    public String getWorkType()
    {
        return workType;
    }

    public void setWorkType(String workType)
    {
        this.workType = workType;
    }

    public String getWorkTypeDesc()
    {
        return workTypeDesc;
    }

    public void setWorkTypeDesc(String workTypeDesc)
    {
        this.workTypeDesc = workTypeDesc;
    }

    public String getEmpId()
    {
        return empId;
    }

    public void setEmpId(String empId)
    {
        this.empId = empId;
    }

    public String getEmpName()
    {
        return empName;
    }

    public void setEmpName(String empName)
    {
        this.empName = empName;
    }

    public String getEmpCnt()
    {
        return empCnt;
    }

    public void setEmpCnt(String empCnt)
    {
        this.empCnt = CommonUtil.convertMoney(empCnt);
    }

    public String getUpdDateTime()
    {
        return updDateTime;
    }

    public void setUpdDateTime(String updDateTime)
    {
        this.updDateTime = updDateTime;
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
