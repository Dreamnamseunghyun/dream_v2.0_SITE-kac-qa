package intf.enhance.dymos.pda.mawh.dao.sqlImpl;

import intf.enhance.dymos.pda.mawh.dao.IfPtWhListDAO;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;

/**
 * 부품창고 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="ifPtWhListDAOTarget"
 * @spring.txbn id="ifPtWhListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfPtWhListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfPtWhListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param ifPtWhCommonDTO
     * @return List
     */
    public List findPtWhList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT						");
        query.append("        comp_no compNo,    	");
        query.append("        wcode wCode,			");
        query.append("        wname wName			");
        query.append("FROM TAWAREHOUSE				");
        query.append("WHERE 1 = 1    				");
        query.append(this.getWhere(map));

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param ifPtWhCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(Map map)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.getAndQuery("comp_no", String.valueOf(map.get("compNo")));

        return query.toString();
    }
}