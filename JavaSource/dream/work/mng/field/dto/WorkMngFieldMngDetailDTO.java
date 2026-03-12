package dream.work.mng.field.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * WorkMng Page - Detail DTO
 * @author hyosung
 * @version $Id: WorkMngFieldMngDetailDTO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public class WorkMngFieldMngDetailDTO extends BaseDTO
{
    /** 관리검사현장id*/
    private String mnginsfieldId            ="";
    /** 회사No*/
    private String compNo                   ="";
    /** 공통id*/
    private String mnginslstId              ="";
    /** 관리검사명*/
    private String mnginsDesc               =""; 
    /** 상태id*/
    private String mnginsfieldStatus        ="";
    /** 상태명*/
    private String mnginsfieldStatusDesc    ="";
    /** 항공id >>현장id를 찾기위해서 */
    private String aplocId                  ="";
    /** 항공명*/
    private String aplocDesc                ="";
    /** 현장명 */
    private String fdlocId                  ="";
    /** 현장명*/
    private String fdlocDesc                ="";
    /** 수검시작일자*/
    private String startDate                ="";
    /** 수검종료일자*/
    private String endDate                  ="";
    /** 비고*/
    private String remark                   ="";
    public String getMnginslstId()
    {
        return mnginslstId;
    }
    public void setMnginslstId(String mnginslstId)
    {
        this.mnginslstId = mnginslstId;
    }
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getMnginsfieldId()
    {
        return mnginsfieldId;
    }
    public void setMnginsfieldId(String mnginsfieldId)
    {
        this.mnginsfieldId = mnginsfieldId;
    }
    public String getMnginsDesc()
    {
        return mnginsDesc;
    }
    public void setMnginsDesc(String mnginsDesc)
    {
        this.mnginsDesc = mnginsDesc;
    }
    public String getMnginsfieldStatus()
    {
        return mnginsfieldStatus;
    }
    public void setMnginsfieldStatus(String mnginsfieldStatus)
    {
        this.mnginsfieldStatus = mnginsfieldStatus;
    }
    public String getMnginsfieldStatusDesc()
    {
        return mnginsfieldStatusDesc;
    }
    public void setMnginsfieldStatusDesc(String mnginsfieldStatusDesc)
    {
        this.mnginsfieldStatusDesc = mnginsfieldStatusDesc;
    }
    public String getAplocId()
    {
        return aplocId;
    }
    public void setAplocId(String aplocId)
    {
        this.aplocId = aplocId;
    }
    public String getAplocDesc()
    {
        return aplocDesc;
    }
    public void setAplocDesc(String aplocDesc)
    {
        this.aplocDesc = aplocDesc;
    }
    public String getFdlocId()
    {
        return fdlocId;
    }
    public void setFdlocId(String fdlocId)
    {
        this.fdlocId = fdlocId;
    }
    public String getFdlocDesc()
    {
        return fdlocDesc;
    }
    public void setFdlocDesc(String fdlocDesc)
    {
        this.fdlocDesc = fdlocDesc;
    }
    public String getStartDate()
    {
        return startDate;
    }
    public void setStartDate(String startDate)
    {
        this.startDate = startDate;
    }
    public String getEndDate()
    {
        return endDate;
    }
    public void setEndDate(String endDate)
    {
        this.endDate = endDate;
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
