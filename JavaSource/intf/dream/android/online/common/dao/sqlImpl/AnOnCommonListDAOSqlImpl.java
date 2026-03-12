package intf.dream.android.online.common.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.common.dao.AnOnCommonListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnCommonListDAOTarget"
 * @spring.txbn id="anOnCommonListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnCommonListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnCommonListDAO
{
	public List findNextVal(Map map) throws Exception
    {
		String seqName = String.valueOf(map.get("seqName"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT NEXT VALUE FOR " + seqName + " AS NEXTVALUE            ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
}