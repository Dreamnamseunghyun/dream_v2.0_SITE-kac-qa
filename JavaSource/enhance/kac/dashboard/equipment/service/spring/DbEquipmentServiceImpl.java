package enhance.kac.dashboard.equipment.service.spring;

import common.bean.User;
import enhance.kac.dashboard.equipment.dao.DbEquipmentDAO;
import enhance.kac.dashboard.equipment.dto.DbEquipmentDTO;
import enhance.kac.dashboard.equipment.service.DbEquipmentService;


/**
 * 대시보드 - 관리시설 현황
 * @author js.lee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="dbEquipmentServiceTarget"
 * @spring.txbn id="dbEquipmentService"
 * @spring.property name="dbEquipmentDAO" ref="dbEquipmentDAO"
 */
public class DbEquipmentServiceImpl implements DbEquipmentService
{
    private DbEquipmentDAO dbEquipmentDAO = null;

    public DbEquipmentDAO getDbEquipmentDAO() {
		return dbEquipmentDAO;
	}

	public void setDbEquipmentDAO(DbEquipmentDAO dbEquipmentDAO) {
		this.dbEquipmentDAO = dbEquipmentDAO;
	}
	
	@Override
	public String[][] findData(DbEquipmentDTO dbEquipmentDTO, User user)
    {      
        return dbEquipmentDAO.findData(dbEquipmentDTO, user);
    }

}