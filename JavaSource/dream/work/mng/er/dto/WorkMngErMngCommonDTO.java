package dream.work.mng.er.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;
public class WorkMngErMngCommonDTO extends BaseDTO
{
    /** 회사*/
    private String compNo           ="";
    /** 지적사항Id*/
    private String mnginserId       =""; 
    
    /** 필터 - 관리검사Id*/
    private String filterMnginslstId      =""; 
    /** 필터 - 관리검사명*/
    private String filterMnginsDesc       ="";
    /** 필터 - 공항id*/
    private String filterAplocId            ="";
    /** 필터 - 공하명*/
    private String filterAplocDesc          ="";
    /** 필터 - 현장id*/
    private String filterFdlocId            ="";
    /** 필터 - 현장명*/
    private String filterFdlocDesc          ="";
    /** 필터 - 수검기간start*/
    private String filterStartDate          ="";
    /** 필터 - 수검기간endDate*/
    private String filterEndDate            ="";
    /** 필터 - 중요정도id*/
    private String filterImptGrade          ="";
    /** 필터 - 중요정도명*/
    private String filterImptGradeDesc      ="";
    /** 필터 - 종결여부id*/
    private String filterMnginserStatus           ="";
    /** 필터 - 종결여부명*/
    private String filterMnginserStatusDesc ="";
    /** 필터 - 지적사항제목*/
    private String filterDescription        ="";
    /** 필터 - 팀장*/
    private String filterTleader            ="";
    /** 필터 - 검사관*/
    private String filterExaminer           ="";
    /** 필터 - 부적합사항*/
    private String filterNonconformity      ="";
    /** 필터 - 조치사항*/
    private String filterRecommend          ="";
    /** 필터 - 조치결과*/
    private String filterResult             ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getMnginserId()
    {
        return mnginserId;
    }
    public void setMnginserId(String mnginserId)
    {
        this.mnginserId = mnginserId;
    }
    public String getFilterMnginslstId()
    {
        return filterMnginslstId;
    }
    public void setFilterMnginslstId(String filterMnginslstId)
    {
        this.filterMnginslstId = filterMnginslstId;
    }
    public String getFilterMnginsDesc()
    {
        return filterMnginsDesc;
    }
    public void setFilterMnginsDesc(String filterMnginsDesc)
    {
        this.filterMnginsDesc = filterMnginsDesc;
    }
    public String getFilterAplocId()
    {
        return filterAplocId;
    }
    public void setFilterAplocId(String filterAplocId)
    {
        this.filterAplocId = filterAplocId;
    }
    public String getFilterAplocDesc()
    {
        return filterAplocDesc;
    }
    public void setFilterAplocDesc(String filterAplocDesc)
    {
        this.filterAplocDesc = filterAplocDesc;
    }
    public String getFilterFdlocId()
    {
        return filterFdlocId;
    }
    public void setFilterFdlocId(String filterFdlocId)
    {
        this.filterFdlocId = filterFdlocId;
    }
    public String getFilterFdlocDesc()
    {
        return filterFdlocDesc;
    }
    public void setFilterFdlocDesc(String filterFdlocDesc)
    {
        this.filterFdlocDesc = filterFdlocDesc;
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
    public String getFilterImptGrade()
    {
        return filterImptGrade;
    }
    public void setFilterImptGrade(String filterImptGrade)
    {
        this.filterImptGrade = filterImptGrade;
    }
    public String getFilterImptGradeDesc()
    {
        return filterImptGradeDesc;
    }
    public void setFilterImptGradeDesc(String filterImptGradeDesc)
    {
        this.filterImptGradeDesc = filterImptGradeDesc;
    }
    public String getFilterMnginserStatus()
    {
        return filterMnginserStatus;
    }
    public void setFilterMnginserStatus(String filterMnginserStatus)
    {
        this.filterMnginserStatus = filterMnginserStatus;
    }
    public String getFilterMnginserStatusDesc()
    {
        return filterMnginserStatusDesc;
    }
    public void setFilterMnginserStatusDesc(String filterMnginserStatusDesc)
    {
        this.filterMnginserStatusDesc = filterMnginserStatusDesc;
    }
    public String getFilterDescription()
    {
        return filterDescription;
    }
    public void setFilterDescription(String filterDescription)
    {
        this.filterDescription = filterDescription;
    }
    public String getFilterTleader()
    {
        return filterTleader;
    }
    public void setFilterTleader(String filterTleader)
    {
        this.filterTleader = filterTleader;
    }
    public String getFilterExaminer()
    {
        return filterExaminer;
    }
    public void setFilterExaminer(String filterExaminer)
    {
        this.filterExaminer = filterExaminer;
    }
    public String getFilterNonconformity()
    {
        return filterNonconformity;
    }
    public void setFilterNonconformity(String filterNonconformity)
    {
        this.filterNonconformity = filterNonconformity;
    }
    public String getFilterRecommend()
    {
        return filterRecommend;
    }
    public void setFilterRecommend(String filterRecommend)
    {
        this.filterRecommend = filterRecommend;
    }
    public String getFilterResult()
    {
        return filterResult;
    }
    public void setFilterResult(String filterResult)
    {
        this.filterResult = filterResult;
    }
    
}
