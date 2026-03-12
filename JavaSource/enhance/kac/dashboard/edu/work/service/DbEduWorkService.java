package enhance.kac.dashboard.edu.work.service;

import common.bean.User;
import enhance.kac.dashboard.edu.work.dto.DbEduWorkDTO;


/**
 * 대시보드 - 유지보수자 현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface DbEduWorkService
{     
	public String[][] findData(DbEduWorkDTO dbEduWorkDTO, User user);    
}
