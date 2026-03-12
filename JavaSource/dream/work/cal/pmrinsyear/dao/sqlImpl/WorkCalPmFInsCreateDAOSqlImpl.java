package dream.work.cal.pmrinsyear.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import common.util.QuerySqlBuffer;
import dream.work.cal.pmrinsyear.dao.WorkCalPmFInsCreateDAO;
import dream.work.cal.pmrinsyear.dto.WorkCalPmFInsCreateDTO;

/**
 * 비행점검 일정생성 POP dao
 * @author  kim21017
 * @version $Id: WorkCalPmFInsCreateDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmFInsCreateDAOTarget"
 * @spring.txbn id="workCalPmFInsCreateDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmFInsCreateDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkCalPmFInsCreateDAO
{
	/**
     * Create Schedule
     * @author kim21017
     * @version $Id: WorkCalPmFInsCreateDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param id
     * @param compNo
     * @return
     */
    public int createEvntSched(WorkCalPmFInsCreateDTO workCalPmFInsCreateDTO, String pmId, String pmEventSchedId, User user)
    {
    	
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("INSERT INTO TAPMEVENTSCHED 		");
    	query.append("	(comp_no, 	pmeventsched_id, 	");
    	query.append("	 pm_id, 	plan_date		 	");
    	query.append(") VALUES (  						");
    	query.append("   ?,			?, 					");
    	query.append("   ?, 		?					");
    	query.append(")									");

        Object[] objects = new Object[]{
        		user.getCompNo()
        		,pmEventSchedId
        		,pmId
        		,workCalPmFInsCreateDTO.getCreateDate()
        };
        
        return  this.getJdbcTemplate().update(query.toString(),objects);
    }
    
    /**
     * Schedule Relation
     * @author kim21017
     * @version $Id: WorkCalPmFInsCreateDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param pmEventSchedId
     * @param pmInsSchedId
     * @return
     */
    public int updatePmInsSchedRlt(String pmEventSchedId, String pmInsSchedId, User user)
    {
    	
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAPMINSSCHED 									");
    	query.append("SET	 p_pminssched_id = ?							");
    	query.append("WHERE  pminssched_id 	 = (SELECT pminssched_id 		");
    	query.append("							FROM   TAPMEVENTSCHED		");
    	query.append("							WHERE  comp_no = ? 			");
    	query.append("							AND    pmeventsched_id = ?)	");

        Object[] objects = new Object[]{
        		pmInsSchedId
        		,user.getCompNo()
        		,pmEventSchedId
        };
        
        return  this.getJdbcTemplate().update(query.toString(),objects);
    }
    
    /**
     * 특별점검 pmId 조회
     * @author hankyul
     * @version $Id: WorkCalPmFInsCreateDAO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param workCalPmFInsCreateDTO
     * @param pmId
     * @return
     */
    public String findEvntPmId(WorkCalPmFInsCreateDTO workCalPmFInsCreateDTO, String pmId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
    	query.append("SELECT  							");
    	query.append("    	pm_id 						");
    	query.append("FROM  TAPMLST  					");
    	query.append("WHERE 1=1 						");
    	query.append("AND 	comp_no 	= ?				");
    	query.append("AND 	p_pm_id 	= ?				");
    	query.append("AND 	work_kind 	= ?				");
    	
    	Object[] objects = new Object[]{
    			user.getCompNo()
    			,pmId
    			,workCalPmFInsCreateDTO.getWorkKind()
        };
     
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString(),objects));
    }

	@Override
	public String findEvntPmCount(WorkCalPmFInsCreateDTO workCalPmFInsCreateDTO, String pmInsSchedId, User user) {
		// TODO Auto-generated method stub
		return null;
	}
}