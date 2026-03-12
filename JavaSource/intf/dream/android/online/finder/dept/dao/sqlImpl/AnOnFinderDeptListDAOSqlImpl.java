package intf.dream.android.online.finder.dept.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.finder.dept.dao.AnOnFinderDeptListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnFinderDeptListDAOTarget"
 * @spring.txbn id="anOnFinderDeptListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnFinderDeptListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnFinderDeptListDAO
{
	public List findDeptList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String deptDesc = String.valueOf(map.get("deptDesc"));
		String deptNo = String.valueOf(map.get("deptNo"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                               ");
        query.append("         x.dept_id id                                ");
        query.append("         ,x.dept_no no                               ");
        query.append("         ,x.description                              ");
        query.append("FROM TADEPT x                                        ");
        query.append("WHERE 1=1                                            ");
        query.getAndQuery("x.comp_no",compNo);
        query.getStringEqualQuery("x.dept_no", deptNo);
        query.getLikeQuery("x.dept_no+x.description", deptDesc);
        
        query.append("ORDER BY dept_no	");
        return getJdbcTemplate().queryForList(query.toString());
    } 
}