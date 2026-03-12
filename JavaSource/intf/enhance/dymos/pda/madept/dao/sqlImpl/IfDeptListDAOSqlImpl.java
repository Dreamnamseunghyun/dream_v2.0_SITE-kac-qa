package intf.enhance.dymos.pda.madept.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.pda.madept.dao.IfDeptListDAO;

/**
 * 보전부서 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="ifDeptListDAOTarget"
 * @spring.txbn id="ifDeptListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfDeptListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfDeptListDAO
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
    public List findDeptList(Map map)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT                                                    ");
        query.append("       x.comp_no                              compNo,     ");
        query.append("       x.dept_no                              deptNo,     ");
        query.append("       x.description                          deptName,   ");
        query.append("      (SELECT a.dept_no");
        query.append("       FROM   TADEPT a");
        query.append("       WHERE  a.dept_id = x.p_dept_id)        pDeptNo		");
        query.append("FROM   TADEPT x                                           ");
    	query.append("WHERE  1 = 1												");
    	query.append("    and x.is_use = 'Y'     								");
    	query.getStringEqualQuery("x.comp_no", String.valueOf(map.get("compNo")));

        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    
}