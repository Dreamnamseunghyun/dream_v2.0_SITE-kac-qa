package dream.asset.list.dto;

import common.bean.BaseDTO;
/**
 * LOV DTO
 * @author youngjoo38
 * @version $Id: LovEqToolAcListDTO.java,v 1.0 2015/12/02 09:12:40 youngjoo38 Exp $
 * @since 1.0
 *
 */
public class LovEqToolAcListDTO extends BaseDTO
{
	/**   설비코드 ID */
	private String equipId			= "";
	/**   설비코드명 */
	private String equipDesc		= "";
	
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
