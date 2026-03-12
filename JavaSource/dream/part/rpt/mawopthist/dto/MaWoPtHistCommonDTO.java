package dream.part.rpt.mawopthist.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 부품사용이력 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaWoPtHistCommonDTO extends BaseDTO
{
    /** 설비Id */
    private String filterEquipId            = "";
    /** 설비명 */
    private String filterEquipDesc          = "";
    /** 부품Id */
    private String filterPartId             = "";
    private String filterPartNo             = "";
    /** 부품명 */
    private String filterPartDesc           = "";
    /** 일자 */
    private String filterStartDate          = "";
    private String filterEndDate            = "";
    /** 위치id - 필터 */
    private String filterEqLocId			= "";
    /** 위치명 - 필터 */
    private String filterEqLocDesc			= "";
	/** 종류id - 필터 */
	private String filterEqCtgId			= "";
	/** 종류명 - 필터 */
	private String filterEqCtgDesc			= "";

	private String partId                   = "";
	private String startDate                = "";
	private String endDate                  = "";
	private String equipId                  = "";
	private String equipDesc                = "";

    public String getFilterEquipId()
    {
        return filterEquipId;
    }

    public void setFilterEquipId(String filterEquipId)
    {
        this.filterEquipId = filterEquipId;
    }

    public String getFilterEquipDesc()
    {
        return filterEquipDesc;
    }

    public void setFilterEquipDesc(String filterEquipDesc)
    {
        this.filterEquipDesc = filterEquipDesc;
    }

    public String getFilterPartId()
    {
        return filterPartId;
    }

    public void setFilterPartId(String filterPartId)
    {
        this.filterPartId = filterPartId;
    }

    public String getFilterPartNo()
    {
        return filterPartNo;
    }

    public void setFilterPartNo(String filterPartNo)
    {
        this.filterPartNo = filterPartNo;
    }

    public String getFilterPartDesc()
    {
        return filterPartDesc;
    }

    public void setFilterPartDesc(String filterPartDesc)
    {
        this.filterPartDesc = filterPartDesc;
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

    public String getPartId()
    {
        return partId;
    }

    public void setPartId(String partId)
    {
        this.partId = partId;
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

    public String getEquipId()
    {
        return equipId;
    }

    public void setEquipId(String equipId)
    {
        this.equipId = equipId;
    }

    public String getEquipDesc()
    {
        return equipDesc;
    }

    public void setEquipDesc(String equipDesc)
    {
        this.equipDesc = equipDesc;
    }
}
