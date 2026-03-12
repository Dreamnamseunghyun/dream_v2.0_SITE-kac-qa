package dream.work.mng.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;
/**
 * WorkMng Page - 공통 DTO
 * @author hyosung
 * @version $Id: WorkMngCommonDTO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public class WorkMngCommonDTO extends BaseDTO
{
    /** 관리검사ID*/
    private String mnginslstId                      ="";
    /** 관리검사No*/
    private String mnginslstNo                      ="";
    /** 회사No*/
    private String compNo                           ="";
    /** Filter - 관리검사명*/
    private String filterDescription                ="";
    /** filter-공항명id*/
    private String filterAplocId                    ="";
    /** filter - 공항명*/
    private String filterAplocDesc                  ="";
    /** filter -현장명Id*/
    private String filterFdlocId                    ="";
    /** filter -현장명*/
    private String filterFdlocDesc                  ="";
    /** filter -시행기간시작*/
    private String filterStartDate                  ="";
    /** filter -시행기간종료*/
    private String filterEndDate                    ="";
    /** filter -상태Type*/
    private String filterMnginslstStatus            ="";
    /** filter -상태 */
    private String filterMnginslstStatusDesc        ="";
    public String getMnginslstId()
    {
        return mnginslstId;
    }
    public void setMnginslstId(String mnginslstId)
    {
        this.mnginslstId = mnginslstId;
    }
    public String getMnginslstNo()
    {
        return mnginslstNo;
    }
    public void setMnginslstNo(String mnginslstNo)
    {
        this.mnginslstNo = mnginslstNo;
    }
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getFilterDescription()
    {
        return filterDescription;
    }
    public void setFilterDescription(String filterDescription)
    {
        this.filterDescription = filterDescription;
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
    public String getFilterMnginslstStatus()
    {
        return filterMnginslstStatus;
    }
    public void setFilterMnginslstStatus(String filterMnginslstStatus)
    {
        this.filterMnginslstStatus = filterMnginslstStatus;
    }
    public String getFilterMnginslstStatusDesc()
    {
        return filterMnginslstStatusDesc;
    }
    public void setFilterMnginslstStatusDesc(String filterMnginslstStatusDesc)
    {
        this.filterMnginslstStatusDesc = filterMnginslstStatusDesc;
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
    
}
