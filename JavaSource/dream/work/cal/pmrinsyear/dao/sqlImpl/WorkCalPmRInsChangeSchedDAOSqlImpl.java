package dream.work.cal.pmrinsyear.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import common.util.QuerySqlBuffer;
import dream.work.cal.pmrinsyear.dao.WorkCalPmRInsChangeSchedDAO;
import dream.work.cal.pmrinsyear.dto.WorkCalPmRInsChangeSchedDTO;

/**
 * 점검일정 변경 dao
 * @author  kim21017
 * @version $Id: WorkCalPmRInsChangeSchedDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmRInsChangeSchedDAOTarget"
 * @spring.txbn id="workCalPmRInsChangeSchedDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmRInsChangeSchedDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkCalPmRInsChangeSchedDAO
{

	@Override
	public int changeSched(String changeDate, String pmInsSchedId, User user) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int changeWkorSched(String changeDate, String pmInsSchedId, User user) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String findStatus(String pmInsSchedId, User user) {
		// TODO Auto-generated method stub
		return null;
	}
}