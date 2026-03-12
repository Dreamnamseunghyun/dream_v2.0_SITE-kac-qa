package dream.work.cal.pmrinsyear.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;

/**
 * 점검일정 변경 dao
 * @author  kim21017
 * @version $Id: WorkCalPmRInsChangeSchedDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkCalPmRInsChangeSchedDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * Change Schedule
     * @author kim21017
     * @version $Id: WorkCalPmRInsChangeSchedDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsChangeSchedDTO
     * @param id
     * @param pmEventSchedId
     * @param user
     * @return
     */
    public int changeSched(String changeDate, String pmInsSchedId, User user);
    public int changeWkorSched(String changeDate, String pmInsSchedId, User user);
    
    public String findStatus(String pmInsSchedId, User user);
}