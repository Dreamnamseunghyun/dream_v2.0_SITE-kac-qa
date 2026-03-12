package enhance.kac.dashboard.equipment.service;

import common.bean.User;
import enhance.kac.dashboard.equipment.dto.DbEquipmentDTO;


/**
 * 대시보드 - 관리시설 현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface DbEquipmentService
{     
	public String[][] findData(DbEquipmentDTO dbEquipmentDTO, User user);    
}
