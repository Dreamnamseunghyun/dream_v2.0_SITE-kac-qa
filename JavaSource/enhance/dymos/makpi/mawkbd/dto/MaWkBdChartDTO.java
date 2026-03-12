package enhance.dymos.makpi.mawkbd.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 설비별 BD 현황 DTO
 * @author  kim21017
 * @version $Id: MaWkBdChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaWkBdChartDTO extends BaseDTO
{
	/** 필터-공장아이디 */
	private String filterPlantDesc 		= "";
	/** 필터-공장명 */
	private String filterPlantId 		= "";
	/** 필터-일자 */
	private String filterWrkDate 		= "";
	
	private String filterStartDate      = "";
	
	private String filterEndDate        = "";
	/** 필터-위치아이디 */
    private String filterEqLocDesc      = "";
    /** 필터-위치명 */
    private String filterEqLocId        = "";
    /** 필터-종류아이디 */
    private String filterEqCtgDesc      = "";
    /** 필터-종류명 */
    private String filterEqCtgId        = "";
	
    private String wkcntStart           = "";
    
    private String wkcntEnd             = "";
    
    private String filterYyyy           = "";
    
    
	public String getFilterYyyy()
    {
        return filterYyyy;
    }
    public void setFilterYyyy(String filterYyyy)
    {
        this.filterYyyy = filterYyyy;
    }
    public String getWkcntStart()
    {
        return wkcntStart;
    }
    public void setWkcntStart(String wkcntStart)
    {
        this.wkcntStart = wkcntStart;
    }
    public String getWkcntEnd()
    {
        return wkcntEnd;
    }
    public void setWkcntEnd(String wkcntEnd)
    {
        this.wkcntEnd = wkcntEnd;
    }
    public String getFilterEqLocDesc()
    {
        return filterEqLocDesc;
    }
    public void setFilterEqLocDesc(String filterEqLocDesc)
    {
        this.filterEqLocDesc = filterEqLocDesc;
    }
    public String getFilterEqLocId()
    {
        return filterEqLocId;
    }
    public void setFilterEqLocId(String filterEqLocId)
    {
        this.filterEqLocId = filterEqLocId;
    }
    public String getFilterEqCtgDesc()
    {
        return filterEqCtgDesc;
    }
    public void setFilterEqCtgDesc(String filterEqCtgDesc)
    {
        this.filterEqCtgDesc = filterEqCtgDesc;
    }
    public String getFilterEqCtgId()
    {
        return filterEqCtgId;
    }
    public void setFilterEqCtgId(String filterEqCtgId)
    {
        this.filterEqCtgId = filterEqCtgId;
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
    public String getFilterPlantDesc() {
		return filterPlantDesc;
	}
	public void setFilterPlantDesc(String filterPlantDesc) {
		this.filterPlantDesc = filterPlantDesc;
	}
	public String getFilterPlantId() {
		return filterPlantId;
	}
	public void setFilterPlantId(String filterPlantId) {
		this.filterPlantId = filterPlantId;
	}
	public String getFilterWrkDate() {
		return filterWrkDate;
	}
	public void setFilterWrkDate(String filterWrkDate) {
		this.filterWrkDate = CommonUtil.convertDate(filterWrkDate);
	}
}
