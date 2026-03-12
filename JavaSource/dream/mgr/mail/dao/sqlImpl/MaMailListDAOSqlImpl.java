package dream.mgr.mail.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.mgr.mail.dao.MaMailListDAO;
import dream.mgr.mail.dto.MaMailCommonDTO;

/**
 * 메일수신자설정 - 목록 dao
 * @author  kim21017
 * @version $Id: MaMailListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMailListDAOTarget"
 * @spring.txbn id="maMailListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMailListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMailListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMailListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMailCommonDTO
     * @return List
     */
    public List findMailList(MaMailCommonDTO maMailCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                   					");
        query.append("       '' AS seqNo,						");
        query.append("       '' AS isDelCheck,					");
        query.append("       x.mail_list_id AS mailListId,		");
        query.append("       x.mail_list_no AS mailListNo,		");
        query.append("       x.description  AS description,		");
        query.append("       x.remark		AS remark,			");
        query.append("       x.cycle		AS transCycle,		");
        query.append("       x.time_type	AS timeType,		");
        query.append("       x.method_type	AS methodType,		");
        query.append("       x.is_use		AS isUse			");
        query.append("FROM   TAMAILLIST x        				");
        query.append("WHERE  1=1               					");
        query.append(this.getWhere(maMailCommonDTO));
        query.append("ORDER by x.mail_list_no       			");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaMailListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMailCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaMailCommonDTO maMailCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        if (!"".equals(maMailCommonDTO.getMailListId()))
        {
            query.getAndQuery("x.mail_list_id", maMailCommonDTO.getMailListId());
            return query.toString();
        }
        query.getLikeQuery("x.description", maMailCommonDTO.getFilterMailDesc());
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaMailListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteMail(String id)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	String mailListId = id;
    	
    	query.append("DELETE FROM TAMAILLIST				");
    	query.append("WHERE mail_list_id = '"+mailListId+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAMAILUSR					");
    	query.append("WHERE mail_list_id = '"+mailListId+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
}