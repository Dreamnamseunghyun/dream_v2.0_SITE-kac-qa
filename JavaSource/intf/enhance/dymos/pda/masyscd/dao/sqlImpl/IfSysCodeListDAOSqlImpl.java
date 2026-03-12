package intf.enhance.dymos.pda.masyscd.dao.sqlImpl;

import intf.enhance.dymos.pda.masyscd.dao.IfSysCodeListDAO;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;

/**
 * 고장코드 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="ifSysCodeListDAOTarget"
 * @spring.txbn id="ifSysCodeListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfSysCodeListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfSysCodeListDAO
{

    public List findStatusList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        String lang = String.valueOf(map.get("lang"));
        
        query.append("SELECT                                                        ");
        query.append("       cdsysd_id id,                                          ");
        query.append("       CDSYSD_NO statusNo,                                    ");
        query.append("       nvl ((select aa.key_name                                         ");
        query.append("             from talang aa                                             ");
        query.append("              where aa.key_type = 'CODESET'                             ");
        query.append("                 and aa.key_no = CDSYSD_NO                              ");
        query.append("                 and aa.lang  = '"+lang+"'),description) as statusName, ");
        query.append("       ord_no ordNo                                           ");
        query.append("FROM   TACDSYSD                                               ");
        query.append("WHERE  1=1                                                    ");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id                          ");
        query.append("                        FROM TACDSYSM                         ");
        query.append("                        WHERE list_type='PM_POINT_RSLT_STATUS'            ");
        query.append("                    )                                         ");
        query.append("  AND is_use ='Y'                                             ");
        query.append("ORDER BY ISNULL(ord_no, '99999999')                                               ");

        return getJdbcTemplate().queryForList(query.toString());
    }

    public List findWoTypeList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        String lang = String.valueOf(map.get("lang"));
        
        query.append("SELECT                                                        ");
        query.append("       cdsysd_id id,                                          ");
        query.append("       CDSYSD_NO codeNo,                                      ");
        query.append("       nvl ((select aa.key_name                                         ");
        query.append("             from talang aa                                             ");
        query.append("              where aa.key_type = 'CODESET'                             ");
        query.append("                 and aa.key_no = CDSYSD_NO                              ");
        query.append("                 and aa.lang  = '"+lang+"'),description) as codeName, ");
        query.append("       ord_no ordNo                                           ");
        query.append("FROM   TACDSYSD                                               ");
        query.append("WHERE  1=1                                                    ");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id                          ");
        query.append("                        FROM TACDSYSM                         ");
        query.append("                        WHERE list_type='WO_TYPE'             ");
        query.append("                    )                                         ");
        query.append("  AND is_use ='Y'                                             ");
        query.append("ORDER BY ISNULL(ord_no, '99999999')           ");

        return getJdbcTemplate().queryForList(query.toString());
    }

    public List findShiftTypeList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        String lang = String.valueOf(map.get("lang"));
        
        query.append("SELECT                                                        ");
        query.append("       cdsysd_id id,                                          ");
        query.append("       CDSYSD_NO codeNo,                                      ");
        query.append("       nvl ((select aa.key_name                                         ");
        query.append("             from talang aa                                             ");
        query.append("              where aa.key_type = 'CODESET'                             ");
        query.append("                 and aa.key_no = CDSYSD_NO                              ");
        query.append("                 and aa.lang  = '"+lang+"'),description) as codeName,   ");
        query.append("       ord_no ordNo                                           ");
        query.append("FROM   TACDSYSD                                               ");
        query.append("WHERE  1=1                                                    ");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id                          ");
        query.append("                        FROM TACDSYSM                         ");
        query.append("                        WHERE list_type='SHIFT_TYPE'          ");
        query.append("                    )                                         ");
        query.append("  AND is_use ='Y'                                             ");
        query.append("ORDER BY ISNULL(ord_no, '99999999')           ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findEqCtgTypeList(Map map)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	String lang = String.valueOf(map.get("lang"));
    	
    	query.append("SELECT                                                        ");
    	query.append("       cdsysd_id id,                                          ");
    	query.append("       CDSYSD_NO codeNo,                                      ");
        query.append("       nvl ((select aa.key_name                                         ");
        query.append("             from talang aa                                             ");
        query.append("              where aa.key_type = 'CODESET'                             ");
        query.append("                 and aa.key_no = CDSYSD_NO                              ");
        query.append("                 and aa.lang  = '"+lang+"'),description) as codeName,   ");
    	query.append("       ord_no ordNo                                           ");
    	query.append("FROM   TACDSYSD                                               ");
    	query.append("WHERE  1=1                                                    ");
    	query.append("  AND  cdsysm_id = (SELECT cdsysm_id                          ");
    	query.append("                        FROM TACDSYSM                         ");
    	query.append("                        WHERE list_type='EQCTG_TYPE'          ");
    	query.append("                    )                                         ");
    	query.append("  AND is_use ='Y'                                             ");
    	query.append("ORDER BY ISNULL(ord_no, '99999999')           ");
    	
    	return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findEqMoldLocList(Map map)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("select a.COMP_NO         as compNo         ");
    	query.append("      , a.cdusrd_no      as eqStrLocNo     ");
    	query.append("      , a.description    as eqStrLocName    ");
    	query.append("from tacdusrd a, tacdusrm b            ");
    	query.append("where a.comp_no = b.comp_no            ");
    	query.append("    and a.cdusrm_id = b.cdusrm_id      ");
    	query.append("    and a.is_use = 'Y'                 ");
    	query.append("    and b.dir_type = 'EQSTRLOC_NO'     ");
    	query.getStringEqualQuery("a.comp_no", String.valueOf(map.get("compNo")));
    	query.append("order by  a.ord_no                      ");

    	
    	return getJdbcTemplate().queryForList(query.toString());
    }
    
}