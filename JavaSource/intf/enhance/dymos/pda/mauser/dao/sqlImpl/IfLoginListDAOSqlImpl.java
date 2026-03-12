package intf.enhance.dymos.pda.mauser.dao.sqlImpl;

import intf.enhance.dymos.pda.mauser.dao.IfLoginListDAO;

import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;

/**
 * 작업결과 - 목록 dao
 * @author  kim21017
 * @version $Id: IfLoginListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="ifLoginListDAOTarget"
 * @spring.txbn id="ifLoginListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfLoginListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfLoginListDAO
{
    
    public int saveLoginLog(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TALOGINCCLOG (									");
        query.append("	logincclog_id,				comp_no,						");
        query.append("	user_id,					login_date,						");
        query.append("	login_time,					login_terminal,					");
        query.append("	terminal_no													");
        query.append("	)															");
        query.append("select  NEXT VALUE FOR SQALOGINCCLOG_ID as logincclog_id             ");
        query.append("          , a.comp_no                                         ");
        query.append("          , a.user_id                                         ");
        query.append("          , CONVERT(VARCHAR, GETDATE(), 112) as login_date         ");
        query.append("          , sysdate as login_time                             ");
        query.append("          , ?    as login_terminal                            ");
        query.append("          , ?    as login_terminal                            ");
        query.append("from tauser a                                                 ");
        query.append("where a.comp_no = ?                                           ");
        query.append("      and a.user_no = ?                                       ");

        
        Object [] object = new Object[]{
        		convertString(map.get("terminalType"))
        		,convertString(map.get("terminalNo"))
        		,convertString(map.get("compNo"))
        		,convertString(map.get("userNo"))
        };

        return getJdbcTemplate().update(query.toString(), object);
    }
 
    

}