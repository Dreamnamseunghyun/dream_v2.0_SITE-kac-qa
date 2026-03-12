package enhance.dymos.mawo.madaily.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 *  상세 DTO
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 */
public class MaWoDailyDetailDTO extends BaseDTO
{
	/**  */
	private String wodaylistId     = "";
	/**  */
    private String updBy            = "";
    /**  */
    private String updDate          = "";
    /**  */
    private String woDate           = "";
    /**  */
    private String wodaylistStatus  = "";
    /**  */
    private String wodaylistStatusDesc  = "";
    /**  */
    private String woDept           = "";
    /**  */
    private String woDeptDesc       = "";
    /**  */
    private String pmCnt            = "";
    /**  */
    private String bmCnt            = "";
    /**  */
    private String cmCnt            = "";
    /**  */
    private String totCnt           = "";
    /**  */
    private String remark           = "";
    
    public String getWodaylistId()
    {
        return wodaylistId;
    }
    public void setWodaylistId(String wodaylistId)
    {
        this.wodaylistId = wodaylistId;
    }
    public String getUpdBy()
    {
        return updBy;
    }
    public void setUpdBy(String updBy)
    {
        this.updBy = updBy;
    }
    public String getUpdDate()
    {
        return updDate;
    }
    public void setUpdDate(String updDate)
    {
        this.updDate = CommonUtil.convertDate(updDate);
    }
    public String getWoDate()
    {
        return woDate;
    }
    public void setWoDate(String woDate)
    {
        this.woDate = CommonUtil.convertDate(woDate);
    }
    public String getWodaylistStatus()
    {
        return wodaylistStatus;
    }
    public void setWodaylistStatus(String wodaylistStatus)
    {
        this.wodaylistStatus = wodaylistStatus;
    }
    public String getWodaylistStatusDesc()
    {
        return wodaylistStatusDesc;
    }
    public void setWodaylistStatusDesc(String wodaylistStatusDesc)
    {
        this.wodaylistStatusDesc = wodaylistStatusDesc;
    }
    public String getWoDept()
    {
        return woDept;
    }
    public void setWoDept(String woDept)
    {
        this.woDept = woDept;
    }
    public String getWoDeptDesc()
    {
        return woDeptDesc;
    }
    public void setWoDeptDesc(String woDeptDesc)
    {
        this.woDeptDesc = woDeptDesc;
    }
    public String getPmCnt()
    {
        return pmCnt;
    }
    public void setPmCnt(String pmCnt)
    {
        this.pmCnt = pmCnt;
    }
    public String getBmCnt()
    {
        return bmCnt;
    }
    public void setBmCnt(String bmCnt)
    {
        this.bmCnt = bmCnt;
    }
    public String getCmCnt()
    {
        return cmCnt;
    }
    public void setCmCnt(String cmCnt)
    {
        this.cmCnt = cmCnt;
    }
    public String getTotCnt()
    {
        return totCnt;
    }
    public void setTotCnt(String totCnt)
    {
        this.totCnt = totCnt;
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
