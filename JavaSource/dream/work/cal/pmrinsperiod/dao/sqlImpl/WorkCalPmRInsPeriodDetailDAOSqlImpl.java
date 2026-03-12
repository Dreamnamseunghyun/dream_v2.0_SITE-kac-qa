package dream.work.cal.pmrinsperiod.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.work.cal.pmrinsperiod.dao.WorkCalPmRInsPeriodDetailDAO;
import dream.work.cal.pmrinsperiod.dto.WorkCalPmRInsPeriodDetailDTO;

/**
 * 예방작업일정(기간) - 상세 dao
 *
 * @author kim21017
 * @version $Id: WorkCalPmRInsPeriodDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="workCalPmRInsPeriodDetailDAOTarget"
 * @spring.txbn id="workCalPmRInsPeriodDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmRInsPeriodDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkCalPmRInsPeriodDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkCalPmRInsPeriodDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param buttonId
     * @return
     */
    public WorkCalPmRInsPeriodDetailDTO findDetail(String pmSchedId, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        String compNo = user.getCompNo();

        query.append("SELECT																			");
        query.append("       x.pminssched_id pmSchedId,      												");
        query.append("       x.plan_date planDate,														");
        query.append("       x.sched_date schedDate,													");
        query.append("       y.pm_id pmId,        														");
        query.append("       y.pm_no pmNo,        														");
        query.append("       y.description pmDesc,														");
        query.append("		STUFF((SELECT ',' + b.description											");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b											");
        query.append("			WHERE a.comp_no = b.comp_no												");
        query.append("				AND a.equip_id = b.equip_id											");
        query.append("				AND a.pm_id = y.pm_id												");
        query.append("				AND a.comp_no = y.comp_no											");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,								");
        query.append("       (SELECT description														");
        query.append("          FROM TADEPT																");
        query.append("         WHERE comp_no = y.comp_no												");
        query.append("           AND dept_id = y.dept_id) deptDesc,										");
        query.append("       dbo.SFACODE_TO_DESC(y.pm_type,y.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') pmType,						");
        query.append("       dbo.SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"') scheduleType,		");
        query.append("       y.cycle cycle,																");
        query.append("       y.period_type periodType,													");
        query.append("       x.pmsched_status pmSchedStatus,											");
        query.append("       y.remark remark,															");
        query.append("       y.USAGE usage															");
        query.append("FROM TAPMINSSCHED x, TAPMLST y														");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("  AND x.pm_id = y.pm_id															");
        query.append("  AND  x.pminssched_id 	= "+pmSchedId+"											");
        query.append("  AND  x.comp_no 		= '"+compNo+"'												");

        WorkCalPmRInsPeriodDetailDTO workCalPmRInsPeriodDetailDTO =
        		(WorkCalPmRInsPeriodDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkCalPmRInsPeriodDetailDTO()));

        return workCalPmRInsPeriodDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkCalPmRInsPeriodDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsPeriodDetailDTO
     * @return
     */
    public int updateDetail(WorkCalPmRInsPeriodDetailDTO workCalPmRInsPeriodDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAPMINSSCHED SET		");
    	query.append("	sched_date			= ?		");
    	query.append("WHERE pminssched_id 	= ?		");
    	query.append("  AND comp_no 		= ?		");

    	Object[] objects = new Object[] {
    			workCalPmRInsPeriodDetailDTO.getSchedDate(),
    			workCalPmRInsPeriodDetailDTO.getPmSchedId(),
    			workCalPmRInsPeriodDetailDTO.getCompNo()
    	};

    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkCalPmRInsPeriodDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsPeriodDetailDTO
     * @return
     */
    public int inputDetail(WorkCalPmRInsPeriodDetailDTO workCalPmRInsPeriodDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAPMINSSCHED (                               	");
    	query.append("  comp_no,    pminssched_id,  pm_id,   plan_init_date,		");
    	query.append("  plan_date, pmsched_status,       sched_date    			");
    	query.append(")	VALUES (                                                ");
    	query.append("  ?,         NEXT VALUE FOR SQAPMSCHED_ID, ?,   ?,        ");
    	query.append("  ?,         ?,             ?            					");
    	query.append(")                                                         ");

    	Object[] objects = new Object[] {
    			workCalPmRInsPeriodDetailDTO.getCompNo(),
    			workCalPmRInsPeriodDetailDTO.getPmId(),
    			workCalPmRInsPeriodDetailDTO.getSchedDate(),
    			workCalPmRInsPeriodDetailDTO.getSchedDate(),
    			"P",
    			workCalPmRInsPeriodDetailDTO.getSchedDate()
    	};

    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}