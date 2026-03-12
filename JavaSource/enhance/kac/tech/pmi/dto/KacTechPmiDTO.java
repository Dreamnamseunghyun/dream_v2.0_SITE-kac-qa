package enhance.kac.tech.pmi.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 성능점검일지 - DTO
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacTechPmiDTO extends BaseDTO
{
	/** filter from date */
	private String filterEquipId 		= "";
	/** filter to date */
	private String filterEquipDesc 		= "";
	/** filter 설비위치 ID */
	private String filterYyyymm 		= "";
	/** filter 설비위치 ID */
    private String equipId              = "";
    
    private String fromDate             = "";
    private String toDate               = "";
    private String locDesc              = "";
   
    public String getLocDesc()
    {
        return locDesc;
    }
    public void setLocDesc(String locDesc)
    {
        this.locDesc = locDesc;
    }
    public String getFromDate()
    {
        return fromDate;
    }
    public void setFromDate(String fromDate)
    {
        this.fromDate = CommonUtil.convertDate(fromDate);
    }
    public String getToDate()
    {
        return toDate;
    }
    public void setToDate(String toDate)
    {
        this.toDate = CommonUtil.convertDate(toDate);
    }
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
    public String getFilterYyyymm()
    {
        return filterYyyymm;
    }
    public void setFilterYyyymm(String filterYyyymm)
    {
        this.filterYyyymm = filterYyyymm;
    }
    public String getEquipId()
    {
        return equipId;
    }
    public void setEquipId(String equipId)
    {
        this.equipId = equipId;
    }
}
