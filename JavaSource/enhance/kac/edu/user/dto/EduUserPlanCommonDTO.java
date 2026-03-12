package enhance.kac.edu.user.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 개인별훈련계획 CommonDTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduUserPlanCommonDTO extends BaseDTO
{
    /** 사원 ID */
    private String filterEmpId              = "";
    /** 사원명 */
    private String filterEmpName            = "";
    /** 부서 ID */
    private String filterDeptId             = "";
    /** 부서명 */
    private String filterDeptDesc           = "";
    /** 교육과정 ID */
    private String filterEduCrslstId        = "";
    /** 교육과정명 */
    private String filterEduCrslstDesc      = "";
    /** 훈련계획시작일 Start */
    private String filterPlanStartDate      = "";
    /** 훈련계획시작일 End */
    private String filterPlanEndDate        = "";
    /** 훈련계획종료일 Start */
    private String filterPlanStartDate2     = "";
    /** 훈련계획종료일 End */
    private String filterPlanEndDate2       = "";
    /** 훈련실행시작일 Start */
    private String filterResultStartDate    = "";
    /** 훈련실행시작일 End */
    private String filterResultEndDate      = "";
    /** 훈련실행종료일 Start */
    private String filterResultStartDate2   = "";
    /** 훈련실행종료일 End */
    private String filterResultEndDate2     = "";
    /** 훈련진행상태 */
    private String filterEduStatus          = "";
    /** 훈련진행상태명 */
    private String filterEduStatusDesc      = "";
    /** 훈련계획명 */
    private String filterEduUserPlanDesc    = "";
    /** 훈련계획 ID */
    private String eduUserPlanId            = "";
    /** Notice에서 조회 변수 */
    private String filterMainNotice         = "";
    
    public String getFilterEmpId()
    {
        return filterEmpId;
    }
    public void setFilterEmpId(String filterEmpId)
    {
        this.filterEmpId = filterEmpId;
    }
    public String getFilterEmpName()
    {
        return filterEmpName;
    }
    public void setFilterEmpName(String filterEmpName)
    {
        this.filterEmpName = filterEmpName;
    }
    public String getFilterDeptId()
    {
        return filterDeptId;
    }
    public void setFilterDeptId(String filterDeptId)
    {
        this.filterDeptId = filterDeptId;
    }
    public String getFilterDeptDesc()
    {
        return filterDeptDesc;
    }
    public void setFilterDeptDesc(String filterDeptDesc)
    {
        this.filterDeptDesc = filterDeptDesc;
    }
    public String getFilterEduCrslstId()
    {
        return filterEduCrslstId;
    }
    public void setFilterEduCrslstId(String filterEduCrslstId)
    {
        this.filterEduCrslstId = filterEduCrslstId;
    }
    public String getFilterEduCrslstDesc()
    {
        return filterEduCrslstDesc;
    }
    public void setFilterEduCrslstDesc(String filterEduCrslstDesc)
    {
        this.filterEduCrslstDesc = filterEduCrslstDesc;
    }
    public String getFilterPlanStartDate()
    {
        return filterPlanStartDate;
    }
    public void setFilterPlanStartDate(String filterPlanStartDate)
    {
        this.filterPlanStartDate = CommonUtil.convertDate(filterPlanStartDate);
    }
    public String getFilterPlanEndDate()
    {
        return filterPlanEndDate;
    }
    public void setFilterPlanEndDate(String filterPlanEndDate)
    {
        this.filterPlanEndDate = CommonUtil.convertDate(filterPlanEndDate);
    }
    public String getFilterResultStartDate()
    {
        return filterResultStartDate;
    }
    public void setFilterResultStartDate(String filterResultStartDate)
    {
        this.filterResultStartDate = CommonUtil.convertDate(filterResultStartDate);
    }
    public String getFilterResultEndDate()
    {
        return filterResultEndDate;
    }
    public void setFilterResultEndDate(String filterResultEndDate)
    {
        this.filterResultEndDate = CommonUtil.convertDate(filterResultEndDate);
    }
    public String getFilterEduStatus()
    {
        return filterEduStatus;
    }
    public void setFilterEduStatus(String filterEduStatus)
    {
        this.filterEduStatus = filterEduStatus;
    }
    public String getFilterEduStatusDesc()
    {
        return filterEduStatusDesc;
    }
    public void setFilterEduStatusDesc(String filterEduStatusDesc)
    {
        this.filterEduStatusDesc = filterEduStatusDesc;
    }
    public String getFilterEduUserPlanDesc()
    {
        return filterEduUserPlanDesc;
    }
    public void setFilterEduUserPlanDesc(String filterEduUserPlanDesc)
    {
        this.filterEduUserPlanDesc = filterEduUserPlanDesc;
    }
    public String getEduUserPlanId()
    {
        return eduUserPlanId;
    }
    public void setEduUserPlanId(String eduUserPlanId)
    {
        this.eduUserPlanId = eduUserPlanId;
    }
    public String getFilterMainNotice()
    {
        return filterMainNotice;
    }
    public void setFilterMainNotice(String filterMainNotice)
    {
        this.filterMainNotice = filterMainNotice;
    }
    public String getFilterPlanStartDate2()
    {
        return filterPlanStartDate2;
    }
    public void setFilterPlanStartDate2(String filterPlanStartDate2)
    {
        this.filterPlanStartDate2 = CommonUtil.convertDate(filterPlanStartDate2);
    }
    public String getFilterPlanEndDate2()
    {
        return filterPlanEndDate2;
    }
    public void setFilterPlanEndDate2(String filterPlanEndDate2)
    {
        this.filterPlanEndDate2 = CommonUtil.convertDate(filterPlanEndDate2);
    }
    public String getFilterResultStartDate2()
    {
        return filterResultStartDate2;
    }
    public void setFilterResultStartDate2(String filterResultStartDate2)
    {
        this.filterResultStartDate2 = CommonUtil.convertDate(filterResultStartDate2);
    }
    public String getFilterResultEndDate2()
    {
        return filterResultEndDate2;
    }
    public void setFilterResultEndDate2(String filterResultEndDate2)
    {
        this.filterResultEndDate2 = CommonUtil.convertDate(filterResultEndDate2);
    }
}
