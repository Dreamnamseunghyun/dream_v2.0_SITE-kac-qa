package enhance.kac.dashboard.equipment.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.dashboard.equipment.dao.DbEquipmentDAO;
import enhance.kac.dashboard.equipment.dto.DbEquipmentDTO;

/**
 * 대시보드 - 관리시설 현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="dbEquipmentDAOTarget"
 * @spring.txbn id="dbEquipmentDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DbEquipmentDAOOraImpl extends BaseJdbcDaoSupportOra implements DbEquipmentDAO
{

	@Override
	public String[][] findData(DbEquipmentDTO dbEquipmentDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 													");
        query.append(" 		COUNT(DECODE(x.eqctg_type,'AS',1)) 		ASCNT		");
        query.append("		,COUNT(DECODE(x.eqctg_type,'UT',1)) 	UTCNT		");
        query.append("		,COUNT(DECODE(x.eqctg_type,'IT',1)) 	ITCNT		");
        query.append("FROM TAEQUIPMENT x										");
        query.append("WHERE 1=1                                                 ");
        query.append("  AND  x.comp_no = "+user.getCompNo()+"	                ");
        query.append("	AND x.eq_status not in ('D','X')						");
        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("AND x.eqloc_id IN (    SELECT eqloc_id                            	");
        	query.append("                        FROM TAEQLOC                            		");
        	query.append("                        WHERE comp_no = "+user.getCompNo()+"			");
        	query.append("                        START wITH eqloc_id = "+user.getEqLocId()+"	");
        	query.append("                        CONNECT BY PRIOR eqloc_id = p_eqloc_id    	");
        	query.append("                    )                                            		");
		}

        
        return QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString()));

    }
    
}