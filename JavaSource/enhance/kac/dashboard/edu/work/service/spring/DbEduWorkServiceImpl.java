package enhance.kac.dashboard.edu.work.service.spring;

import common.bean.User;
import enhance.kac.dashboard.edu.work.dao.DbEduWorkDAO;
import enhance.kac.dashboard.edu.work.dto.DbEduWorkDTO;
import enhance.kac.dashboard.edu.work.service.DbEduWorkService;


/**
 * 대시보드 - 유지보수자 현황
 * @author js.lee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="dbEduWorkServiceTarget"
 * @spring.txbn id="dbEduWorkService"
 * @spring.property name="dbEduWorkDAO" ref="dbEduWorkDAO"
 */
public class DbEduWorkServiceImpl implements DbEduWorkService
{
    private DbEduWorkDAO dbEduWorkDAO = null;

    public DbEduWorkDAO getDbEduWorkDAO() {
		return dbEduWorkDAO;
	}

	public void setDbEduWorkDAO(DbEduWorkDAO dbEduWorkDAO) {
		this.dbEduWorkDAO = dbEduWorkDAO;
	}
	
	@Override
	public String[][] findData(DbEduWorkDTO dbEduWorkDTO, User user)
    {      
        return dbEduWorkDAO.findData(dbEduWorkDTO, user);
    }

}