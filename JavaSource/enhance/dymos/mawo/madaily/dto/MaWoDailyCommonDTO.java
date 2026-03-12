package enhance.dymos.mawo.madaily.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 공통 DTO
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * 
 */
public class MaWoDailyCommonDTO extends BaseDTO
{
	/** 작업일자 From */
	private String startDate    = "";
	/** 작업일지 To */
    private String endDate      = "";
    /** 부서ID */
    private String deptId       = "";
    /** 부서명 */
    private String deptDesc     = "";
    /** 일일작업ID */
    private String wodaylistId  = "";
    /** 팝업 작업일자 */
    private String popupWorkDate    = "";
    /** 팝업 부서 ID */
    private String popupDeptId      = "";
    /** 팝업 부서 Desc */
    private String popupDeptDesc    = "";
    /** 설비위치*/
    private String filterEqLocId = "";
    /** 설비위치명*/
    private String filterEqLocDesc  ="";

    /** 종류id*/
    private String filterEqCtgId    ="";
    /** 종류명*/
    private String filterEqCtgDesc  ="";

    /** 필터-작업종류 */
    private String filterWoTypeId       = "";
    /** 필터-작업종류 명 */
    private String filterWoTypeDesc     = "";

    /** 필터-작업형태 */
    private String filterPmTypeId       = "";
    /** 필터-작업형태 명 */
    private String filterPmTypeDesc     = "";
    /** 작업분류ID */
    private String filterWorkKindId     = "";
    /** 작업분류명 */
    private String filterWorkKindDesc   = "";
 
    public String getPopupWorkDate()
    {
        return popupWorkDate;
    }
    public void setPopupWorkDate(String popupWorkDate)
    {
        this.popupWorkDate = CommonUtil.convertDate(popupWorkDate);
    }
    public String getPopupDeptId()
    {
        return popupDeptId;
    }
    public void setPopupDeptId(String popupDeptId)
    {
        this.popupDeptId = popupDeptId;
    }
    public String getPopupDeptDesc()
    {
        return popupDeptDesc;
    }
    public void setPopupDeptDesc(String popupDeptDesc)
    {
        this.popupDeptDesc = popupDeptDesc;
    }
    public String getWodaylistId()
    {
        return wodaylistId;
    }
    public void setWodaylistId(String wodaylistId)
    {
        this.wodaylistId = wodaylistId;
    }
    public String getStartDate()
    {
        return startDate;
    }
    public void setStartDate(String startDate)
    {
        this.startDate = CommonUtil.convertDate(startDate);
    }
    public String getEndDate()
    {
        return endDate;
    }
    public void setEndDate(String endDate)
    {
        this.endDate = CommonUtil.convertDate(endDate);
    }
    public String getDeptId()
    {
        return deptId;
    }
    public void setDeptId(String deptId)
    {
        this.deptId = deptId;
    }
    public String getDeptDesc()
    {
        return deptDesc;
    }
    public void setDeptDesc(String deptDesc)
    {
        this.deptDesc = deptDesc;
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
    public String getFilterEqCtgId()
    {
        return filterEqCtgId;
    }
    public void setFilterEqCtgId(String filterEqCtgId)
    {
        this.filterEqCtgId = filterEqCtgId;
    }
    public String getFilterEqCtgDesc()
    {
        return filterEqCtgDesc;
    }
    public void setFilterEqCtgDesc(String filterEqCtgDesc)
    {
        this.filterEqCtgDesc = filterEqCtgDesc;
    }
    public String getFilterWoTypeId()
    {
        return filterWoTypeId;
    }
    public void setFilterWoTypeId(String filterWoTypeId)
    {
        this.filterWoTypeId = filterWoTypeId;
    }
    public String getFilterWoTypeDesc()
    {
        return filterWoTypeDesc;
    }
    public void setFilterWoTypeDesc(String filterWoTypeDesc)
    {
        this.filterWoTypeDesc = filterWoTypeDesc;
    }
    public String getFilterPmTypeId()
    {
        return filterPmTypeId;
    }
    public void setFilterPmTypeId(String filterPmTypeId)
    {
        this.filterPmTypeId = filterPmTypeId;
    }
    public String getFilterPmTypeDesc()
    {
        return filterPmTypeDesc;
    }
    public void setFilterPmTypeDesc(String filterPmTypeDesc)
    {
        this.filterPmTypeDesc = filterPmTypeDesc;
    }
    public String getFilterWorkKindId()
    {
        return filterWorkKindId;
    }
    public void setFilterWorkKindId(String filterWorkKindId)
    {
        this.filterWorkKindId = filterWorkKindId;
    }
    public String getFilterWorkKindDesc()
    {
        return filterWorkKindDesc;
    }
    public void setFilterWorkKindDesc(String filterWorkKindDesc)
    {
        this.filterWorkKindDesc = filterWorkKindDesc;
    }
}
