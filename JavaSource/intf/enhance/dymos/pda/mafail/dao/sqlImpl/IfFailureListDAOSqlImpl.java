package intf.enhance.dymos.pda.mafail.dao.sqlImpl;

import intf.enhance.dymos.pda.mafail.dao.IfFailureListDAO;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;

/**
 * 고장코드 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="ifFailureListDAOTarget"
 * @spring.txbn id="ifFailureListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfFailureListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfFailureListDAO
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
    public List findList(Map map)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = String.valueOf(map.get("lang"));
       
        query.append("SELECT                                                            ");
        query.append("       x.comp_no                                compNo,           ");
        query.append("       x.fail_type                              failType,         ");
        query.append("       x.failure_no                             failureNo,        ");
        //query.append("       x.description                            failureName,      ");
        query.append("       nvl ((select aa.key_name                                   ");
        query.append("        from talang aa                                            ");
        query.append("        where aa.key_type = x.key_type                            ");
        query.append("            and aa.key_no = x.key_no                              ");
        query.append("            and aa.lang  = '"+lang+"'),x.description) as failureName,       ");
        query.append("       dbo.SFACODE_TO_DESC(x.fail_type, 'FAILURE_TYPE', 'SYS', x.comp_no,'"+lang+"') failTypeName,         ");
        query.append("       x.ord_no                                 ordNo             ");
        query.append("FROM   TAFAILURE x                                                ");
        query.append("WHERE  1 = 1                                                      ");
        query.append("  AND x.is_use ='Y'                                                ");
        query.getLikeQuery("x.comp_no", String.valueOf(map.get("compNo")));

        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    

    public List findStatusList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = String.valueOf(map.get("lang"));
        
        query.append("SELECT                                                                      ");
        query.append("       cdsysd_id id,                                                        ");
        query.append("       CDSYSD_NO statusNo,                                                  ");
        query.append("       nvl ((select aa.key_name                                             ");
        query.append("             from talang aa                                                 ");
        query.append("              where aa.key_type = 'CODESET'                                 ");
        query.append("                 and aa.key_no = CDSYSD_NO                                  ");
        query.append("                 and aa.lang  = '"+lang+"'),description) as statusName,     ");
        query.append("       ord_no ordNo                                                         ");
        query.append("FROM   TACDSYSD                                                             ");
        query.append("WHERE  1=1                                                                  ");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id                          		      ");
        query.append("                        FROM TACDSYSM                         			  ");
        query.append("                        WHERE list_type='PM_POINT_RSLT_STATUS'              ");
        query.append("                    )                                         			  ");
        query.append("  AND is_use ='Y'                                             			  ");
        query.append("ORDER BY ISNULL(ord_no, '99999999')                                              				  ");

        return getJdbcTemplate().queryForList(query.toString());
    }

    public List findWoTypeList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = String.valueOf(map.get("lang"));
        
        query.append("SELECT                                                                ");
        query.append("       cdsysd_id id,                                                  ");
        query.append("       CDSYSD_NO codeNo,                                              ");
        query.append("       nvl ((select aa.key_name                                       ");
        query.append("             from talang aa                                           ");
        query.append("              where aa.key_type = 'CODESET'                           ");
        query.append("                 and aa.key_no = CDSYSD_NO                            ");
        query.append("                 and aa.lang  = '"+lang+"'),description) as codeName, ");
        query.append("       ord_no ordNo                                                   ");
        query.append("FROM   TACDSYSD                                              			");
        query.append("WHERE  1=1                                                    		");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id                         			");
        query.append("                        FROM TACDSYSM                       		    ");
        query.append("                        WHERE list_type='WO_TYPE'             		");
        query.append("                    )                                         		");
        query.append("  AND is_use ='Y'                                             		");
        query.append("ORDER BY ISNULL(ord_no, '99999999')           ");

        return getJdbcTemplate().queryForList(query.toString());
    }

    public List findShiftTypeList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = String.valueOf(map.get("lang"));
        
        query.append("SELECT                                                        		");
        query.append("       cdsysd_id id,                                          		");
        query.append("       CDSYSD_NO codeNo,                                      		");
        query.append("       nvl ((select aa.key_name                                       ");
        query.append("             from talang aa                                           ");
        query.append("              where aa.key_type = 'CODESET'                           ");
        query.append("                 and aa.key_no = CDSYSD_NO                            ");
        query.append("                 and aa.lang  = '"+lang+"'),description) as codeName, ");
        query.append("       ord_no ordNo                                           		");
        query.append("FROM   TACDSYSD                                               		");
        query.append("WHERE  1=1                                                    		");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id                          		");
        query.append("                        FROM TACDSYSM                         		");
        query.append("                        WHERE list_type='SHIFT_TYPE'          		");
        query.append("                    )                                         		");
        query.append("  AND is_use ='Y'                                             		");
        query.append("ORDER BY ISNULL(ord_no, '99999999')           											");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findEqLocList(Map map)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("select                                         ");
        query.append("    a.comp_no                     as compNo    ");
        query.append("    ,a.eqloc_no                   as eqLocNo   ");
        query.append("    ,a.description                as eqLocName ");
        query.append("    ,(select aa.eqloc_no                       ");
        query.append("      from taeqloc aa                          ");
        query.append("      where a.comp_no = aa.comp_no             ");
        query.append("          and a.p_eqloc_id = aa.eqloc_id       ");
        query.append("      )                           as pEqLocNo  ");
        query.append("from taeqloc a                                 ");
        query.append("where 1=1                                      ");
        query.append("  and a.is_use ='Y'                            ");
        query.getStringEqualQuery("a.comp_no", String.valueOf(map.get("compNo")));
    	
    	return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    public List findEqCtgTypeList(Map map)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	String lang = String.valueOf(map.get("lang"));
    	
    	query.append("SELECT                                                                ");
        query.append("       cdsysd_id id,                                                  ");
        query.append("       CDSYSD_NO codeNo,                                              ");
        query.append("       nvl ((select aa.key_name                                       ");
        query.append("             from talang aa                                           ");
        query.append("              where aa.key_type = 'CODESET'                           ");
        query.append("                 and aa.key_no = CDSYSD_NO                            ");
        query.append("                 and aa.lang  = '"+lang+"'),description) as codeName, ");
        query.append("       ord_no ordNo                                                   ");
        query.append("FROM   TACDSYSD                                               		");
        query.append("WHERE  1=1                                                    		");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id                          		");
        query.append("                        FROM TACDSYSM                         		");
        query.append("                        WHERE list_type='EQCTG_TYPE'          		");
        query.append("                    )                                         		");
        query.append("  AND is_use ='Y'                                             		");
        query.append("ORDER BY ISNULL(ord_no, '99999999')           											");
    	
    	return getJdbcTemplate().queryForList(query.toString());
    }
}