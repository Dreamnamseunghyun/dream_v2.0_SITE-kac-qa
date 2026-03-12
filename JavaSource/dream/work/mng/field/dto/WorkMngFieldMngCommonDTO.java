package dream.work.mng.field.dto;

import common.bean.BaseDTO;
/**
 * WorkMng Page - 공통 DTO
 * @author hyosung
 * @version $Id: WorkMngFieldMngCommonDTO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public class WorkMngFieldMngCommonDTO extends BaseDTO
{
    /** 현장Id*/
    private String mnginsfieldId                    ="";
    /** 회사No*/
    private String compNo                           ="";
    /** 관리검사ID*/
    private String filterMnginslstId                ="";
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
    private String filterMnginsfieldStatus            ="";
    /** filter -상태 */
    private String filterMnginsfieldStatusDesc        ="";
    public String getMnginsfieldId()
    {
        return mnginsfieldId;
    }
    public void setMnginsfieldId(String mnginsfieldId)
    {
        this.mnginsfieldId = mnginsfieldId;
    }
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getFilterMnginslstId()
    {
        return filterMnginslstId;
    }
    public void setFilterMnginslstId(String filterMnginslstId)
    {
        this.filterMnginslstId = filterMnginslstId;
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
        this.filterStartDate = filterStartDate;
    }
    public String getFilterEndDate()
    {
        return filterEndDate;
    }
    public void setFilterEndDate(String filterEndDate)
    {
        this.filterEndDate = filterEndDate;
    }
    public String getFilterMnginsfieldStatus()
    {
        return filterMnginsfieldStatus;
    }
    public void setFilterMnginsfieldStatus(String filterMnginsfieldStatus)
    {
        this.filterMnginsfieldStatus = filterMnginsfieldStatus;
    }
    public String getFilterMnginsfieldStatusDesc()
    {
        return filterMnginsfieldStatusDesc;
    }
    public void setFilterMnginsfieldStatusDesc(String filterMnginsfieldStatusDesc)
    {
        this.filterMnginsfieldStatusDesc = filterMnginsfieldStatusDesc;
    }
    
}
