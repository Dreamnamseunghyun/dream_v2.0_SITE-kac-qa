package intf.enhance.dymos.pda.mawktp.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.pda.mawktp.dao.IfUpWkTypeListDAO;

/**
 * 보전부서 - 목록 dao
 * @author
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="ifUpWkTypeListDAOTarget"
 * @spring.txbn id="ifUpWkTypeListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfUpWkTypeListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfUpWkTypeListDAO
{
    /**
     * grid find
     * @author
     * @version $Id: $
     * @since   1.0
     *
     * @param map
     * @return List
     */
    public List findUpWkTypeList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("select                                                       ");
        query.append("    cdsysd_no                                as UPWKTYPE     ");
        query.append("  , description                              as UPWKTYPENAME ");
        query.append("  ,'!'                                       as PUPWKTYPE    ");
        query.append("from tacdsysd                                                ");
        query.append("where list_type = 'WO_TYPE'                                  ");
        query.append("and cdsysd_no <> 'PMI'                                       ");
        query.append("and is_use = 'Y'                                             ");
        
        
        QuerySqlBuffer qry = new QuerySqlBuffer();
        
        qry.append("select                                                       ");
        qry.append("    param1                                     as wo_type    ");
        qry.append("from tacdsysd                                                ");
        qry.append("where list_type = 'WO_TYPE'                                  ");
        qry.append("and is_use = 'Y'                                             ");
        qry.append("and cdsysd_no <> 'PMI'                                       ");
        qry.append("and param1 is not null                                       ");
        String[] woTypeValue =  qry.toStringSingleArray(getJdbcTemplate().queryForList(qry.toString()));
        
        for (int i = 0; i < woTypeValue.length; i++){
        	query.append("union all                                                    ");
            query.append("select                                                       ");
            query.append("    a.cdsysd_no                              as UPWKTYPE     ");
            query.append("  , a.description                            as UPWKTYPENAME ");
            query.append("  ,(select aa.cdsysd_no                                      ");
            query.append("    from tacdsysd aa                                         ");
            query.append("    where aa.list_type = 'WO_TYPE'                           ");
            query.append("        and aa.param1 = a.list_type  ) as PUPWKTYPE          ");
            query.append("from tacdsysd  a                                             ");
            query.append("where 1=1                                                    ");
            query.getAndQuery("a.list_type", woTypeValue[i]);
            query.append("and a.cdsysd_no <> 'INS'                                     ");
            query.append("and a.is_use = 'Y'                                           ");
        }
        	
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    
}