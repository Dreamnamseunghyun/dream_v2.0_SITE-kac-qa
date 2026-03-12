package intf.dream.android.online.common.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import intf.dream.android.online.common.dao.AnOnCommonListDAO;
/**
 *  dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnCommonListDAOTarget"
 * @spring.txbn id="anOnCommonListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnCommonListDAOOraImpl extends BaseJdbcDaoSupportOra implements AnOnCommonListDAO
{
	public List findNextVal(Map map) throws Exception
    {
		String seqName = String.valueOf(map.get("seqName"));
    	
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT " + seqName + ".nextVal AS NEXTVALUE            ");
        query.append("FROM   DUAL                                            ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
}