package enhance.kac.dashboard.equipment.form;

import common.struts.BaseForm;
import enhance.kac.dashboard.equipment.dto.DbEquipmentDTO;

/**
 * 대시보드 - 관리시설 현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="dbEquipmentForm"
 */
public class DbEquipmentForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private DbEquipmentDTO dbEquipmentDTO = new DbEquipmentDTO();

    public DbEquipmentDTO getDbEquipmentDTO()
    {
        return dbEquipmentDTO;
    }

    public void setDbEquipmentDTO(
            DbEquipmentDTO dbEquipmentDTO)
    {
        this.dbEquipmentDTO = dbEquipmentDTO;
    }
}
