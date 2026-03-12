package dream.work.cal.pmrinsyear.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.cal.pmrinsyear.dao.WorkCalPmRInsChangeSchedDAO;

/**
 * 점검일정 변경 dao
 * @author  kim21017
 * @version $Id: WorkCalPmRInsChangeSchedDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmRInsChangeSchedDAOTarget"
 * @spring.txbn id="workCalPmRInsChangeSchedDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmRInsChangeSchedDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkCalPmRInsChangeSchedDAO
{
	
    public int changeSched(String changeDate, String pmInsSchedId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMINSSCHED SET 		");
    	query.append("		plan_date = ? 			");
    	query.append("		,sched_date = ?			");
    	query.append("WHERE 1=1  					");
    	query.append("  AND comp_no 		= ?		");
    	query.append("  AND pminssched_id 	= ? 	");

        Object[] objects = new Object[]{
        		changeDate
        		,changeDate
        		,user.getCompNo()
        		,pmInsSchedId
        };
        
        return getJdbcTemplate().update(query.toString(),objects);
    }
    
    public int changeWkorSched(String changeDate, String pmInsSchedId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMINSLIST SET 		");
    	query.append("		wkor_date = ? 			");
    	query.append("WHERE 1=1  					");
    	query.append("  AND comp_no 		= ?		");
    	query.append("  AND pminssched_id 	= ? 	");

        Object[] objects = new Object[]{
        		changeDate
        		,user.getCompNo()
        		,pmInsSchedId
        };
        
        return getJdbcTemplate().update(query.toString(),objects);
    }
    
    public String findStatus(String pmInsSchedId, User user)
    {
    	
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT pmsched_status			");
    	query.append("	FROM TAPMINSSCHED	  		");
    	query.append(" WHERE 1=1		 			");
    	query.append("	 AND comp_no 		= ?  	");
    	query.append(" 	 AND pminssched_id 	= ?		");

        Object[] objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(), objects));
    }
}