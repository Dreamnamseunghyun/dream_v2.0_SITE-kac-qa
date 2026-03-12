package enhance.ottogi.maeq.mamstr.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dao.MaEqNotesAppListDAO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppListDTO;

/**
 * 설비기안 목록 dao
 * @author  kim21017
 * @version $Id: MaEqNotesAppListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqNotesAppListDAOTarget"
 * @spring.txbn id="maEqNotesAppListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqNotesAppListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqNotesAppListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqNotesAppListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqNotesAppListDTO
     * @param loginUser
     * @return List
     */
    public List findEqAppList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqNotesAppListDTO maEqNotesAppListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("       1 seqNo,										");
        query.append("       '' isDelCheck,									");
        query.append("       x.equip_id 			equipId,				");
        query.append("       x.eqapplist_id 		eqAppListId,			");
        query.append("       y.eqapp_no 			eqAppId,				");
        query.append("       y.title 				title,					");
        query.getDate("y.req_date", "reqDate");
        query.append(",														");
        query.getDate("y.app_date", "appDate");
        query.append("FROM   TAEQAPPLIST x, TEEQAPPLIST y					");
        query.append("WHERE  x.comp_no = y.comp_no 							");
        query.append("  AND  x.eqapp_id = y.eqapp_id 						");
        query.append(this.getWhere(maEqMstrCommonDTO,maEqNotesAppListDTO,loginUser));
        query.append("ORDER BY x.eqapplist_id								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqNotesAppListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteEqAppList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAEQAPPLIST					");
    	query.append("WHERE  eqapplist_id 	= '"+id+"'			");
    	query.append("  AND  comp_no		= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqNotesAppListDTO maEqNotesAppListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maEqNotesAppListDTO.getEqAppListId()))
        {
            query.getAndQuery("x.eqapplist_id", maEqNotesAppListDTO.getEqAppListId());
            return query.toString();
        }
    	
    	return query.toString();
    }
    
}