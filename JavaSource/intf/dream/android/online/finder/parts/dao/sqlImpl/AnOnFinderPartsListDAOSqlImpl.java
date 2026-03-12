package intf.dream.android.online.finder.parts.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.finder.parts.dao.AnOnFinderPartsListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnFinderPartsListDAOTarget"
 * @spring.txbn id="anOnFinderPartsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnFinderPartsListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnFinderPartsListDAO
{
	public List findPartsList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String partDesc = String.valueOf(map.get("partDesc"));
		String partNo = String.valueOf(map.get("partNo"));
		String wcodeId = String.valueOf(map.get("wcodeId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                               ");
        query.append("         x.part_id id                                ");
        query.append("         ,x.part_no no                               ");
        query.append("         ,x.full_desc  description                   ");
        query.append("FROM TAPARTS x                                       ");
        query.append("WHERE 1=1                                            ");
        query.getAndQuery("x.comp_no",compNo);
        query.append("  AND x.part_id IN ( SELECT part_id FROM TAPTSTOCK WHERE 1=1			");
        query.getStringEqualQuery("comp_no", String.valueOf(map.get("compNo")));
        query.getAndQuery("wcode_id", wcodeId);
        query.append("  			)			");
        query.getAndQuery("x.part_no", partNo);
        query.getLikeQuery("x.full_desc", partDesc);
        query.append("ORDER BY part_no	");
        return getJdbcTemplate().queryForList(query.toString());
    } 

}