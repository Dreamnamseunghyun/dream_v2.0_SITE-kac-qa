package intf.dream.android.online.finder.eqloc.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.finder.eqloc.dao.AnOnFinderEqlocListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnFinderEqlocListDAOTarget"
 * @spring.txbn id="anOnFinderEqlocListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnFinderEqlocListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnFinderEqlocListDAO
{
	public List findEqlocList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String eqLocDesc = String.valueOf(map.get("eqLocDesc"));
		String eqLocNo = String.valueOf(map.get("eqLocNo"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                ");
        query.append("         x.eqloc_id id                                ");
        query.append("         ,x.eqloc_no no                               ");
        query.append("         ,x.full_desc description                     ");
        query.append("FROM TAEQLOC x                                        ");
        query.append("WHERE 1=1                                             ");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("x.eqloc_no",eqLocNo);
        query.getLikeQuery("x.eqloc_no+x.full_desc", eqLocDesc);
        query.append("ORDER BY x.eqloc_no	");
        return getJdbcTemplate().queryForList(query.toString());
    } 
}