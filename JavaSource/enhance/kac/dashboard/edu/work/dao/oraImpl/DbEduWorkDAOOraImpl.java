package enhance.kac.dashboard.edu.work.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.dashboard.edu.work.dao.DbEduWorkDAO;
import enhance.kac.dashboard.edu.work.dto.DbEduWorkDTO;

/**
 * 대시보드 - 유지보수자 현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="dbEduWorkDAOTarget"
 * @spring.txbn id="dbEduWorkDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DbEduWorkDAOOraImpl extends BaseJdbcDaoSupportOra implements DbEduWorkDAO
{

	@Override
	public String[][] findData(DbEduWorkDTO dbEduWorkDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                     																			");
        query.append("        COUNT(1) 															as TOTAL					");
        query.append("        , SUM(CASE WHEN WORK_GROUP = 'C' THEN 1 ELSE 0 END)				as ALLDAY		-- 일근		");
        query.append("        , SUM(CASE WHEN WORK_GROUP IN ('A','B') THEN 1 ELSE 0 END)		as PARTTIME		-- 교대근무      ");
        query.append("FROM  TAEDUWORKTABLE x                                            									");
        query.append("WHERE 1=1                                                            									");
        query.append("  AND  x.comp_no = "+user.getCompNo()+"	                                            				");
        query.append("  AND  x.work_end_date  IS NULL                                     									");
        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("AND x.eqloc_id IN (    SELECT eqloc_id                            								");
        	query.append("                        FROM TAEQLOC                            									");
        	query.append("                        WHERE comp_no = "+user.getCompNo()+"						            	");
        	query.append("                        START wITH eqloc_id = "+user.getEqLocId()+"				            	");
        	query.append("                        CONNECT BY PRIOR eqloc_id = p_eqloc_id    								");
        	query.append("                    )                                            									");
		}
        
        return QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString()));
    }

}