package intf.enhance.dymos.pda.maemp.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.pda.maemp.dao.IfEmpListDAO;
/**
 * 사원 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="ifEmpListDAOTarget"
 * @spring.txbn id="ifEmpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfEmpListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfEmpListDAO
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
    public List findEmpList(Map map)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("select  ");
        query.append("    a.comp_no                                          as compNo                ");
        query.append("    ,a.user_no                                         as userNo                ");
        query.append("    ,a.user_name                                       as userName              ");
        query.append("    ,b.emp_no                                          as empNo                 ");
        query.append("    ,b.emp_name                                        as empName               ");
        query.append("    ,c.dept_no                                         as deptNo                ");
        query.append("    ,c.description                                     as deptName              ");
        query.append("    ,(select aa.wcode                                                           ");
        query.append("       from tawarehouse aa                                                      ");
        query.append("       where c.comp_no = aa.comp_no                                             ");
        query.append("           and c.wcode_id = aa.wcode_id)                       as wcode         ");
        query.append("    ,(select aa.wname                                                           ");
        query.append("       from tawarehouse aa 										              ");
        query.append("       where c.comp_no = aa.comp_no 									          ");
        query.append("           and c.wcode_id = aa.wcode_id)                       as wname         ");
        query.append("    ,(select aa.wkctr_no  											          ");
        query.append("       from tawkctr aa 												          ");
        query.append("       where b.comp_no = aa.comp_no 									          ");
        query.append("           and b.wkctr_id = aa.wkctr_id)                       as wkCtrNo       ");
        query.append("    ,(select aa.description 												      ");
        query.append("       from tawkctr aa 												          ");
        query.append("       where b.comp_no = aa.comp_no 											  ");
        query.append("           and b.wkctr_id = aa.wkctr_id)                       as wkCtrName     ");
        query.append("    ,(select aa.eqloc_no													      ");
        query.append("      from taeqloc aa 													      ");
        query.append("      where  a.comp_no = aa.comp_no 										      ");
        query.append("          and a.eqloc_id = aa.eqloc_id)                        as eqLocNo       ");
        query.append("    ,(select aa.description 												      ");
        query.append("      from taeqloc aa															  ");
        query.append("      where  a.comp_no = aa.comp_no 											  ");
        query.append("          and a.eqloc_id = aa.eqloc_id)                        as eqLocName	  ");
        query.append("    ,a.eqctg_type                                              as eqCtgTypeCode ");
        query.append("    ,dbo.SFACODETODESC(a.eqctg_type, 'EQCTG_TYPE','SYS',a.comp_no) as eqCtgTypeName ");
        query.append("from tauser a, taemp b, tadept c                                                ");
        query.append("where a.comp_no = b.comp_no                                                     ");
        query.append("    and a.emp_id = b.emp_id                                                     ");
        query.append("    and b.comp_no = c.comp_no                                                   ");
        query.append("    and b.dept_id = c.dept_id                                                   ");
        query.append("    and a.is_use = 'Y'                                                         ");
        query.append("    and b.is_join = 'Y'                                                         ");
        query.append("    and c.is_use = 'Y'                                                         ");
        query.getStringEqualQuery("a.comp_no", String.valueOf(map.get("compNo")));
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    public List findWkCtrList(Map map)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("select                                       ");
        query.append("    a.comp_no           as compNo            ");
        query.append("    ,a.wkctr_no         as wkCtrNo           ");
        query.append("    ,a.description      as wkCtrName         ");
        query.append("    ,(select aa.wkctr_no                     ");
        query.append("      from tawkctr aa                        ");
        query.append("      where a.comp_no = aa.comp_no                       ");
        query.append("          and a.p_wkctr_id = aa.wkctr_id)  as pWkCtrNo   ");
        query.append("from tawkctr a                                           ");
        query.append("where 1=1                                                ");
        query.append("  and a.is_use ='Y'                                      ");
        query.getStringEqualQuery("a.comp_no", String.valueOf(map.get("compNo")));
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    public List findDeptList(Map map)
    { 
    	QuerySqlBuffer query = new QuerySqlBuffer(); 
    	
    	query.append("SELECT                                                    ");
        query.append("       a.comp_no                              compNo      ");
        query.append("      ,a.dept_no                              deptNo      ");
        query.append("      ,a.description                          deptName    ");
        query.append("      ,(SELECT aa.dept_no                                 ");
        query.append("        FROM   TADEPT aa                                  ");
        query.append("        WHERE  aa.comp_no = a.comp_no                     ");
        query.append("            and aa.dept_id = a.p_dept_id)        pDeptNo  ");
        query.append("FROM   TADEPT a                                           ");
        query.append("WHERE  1 = 1                                              ");
        query.append("  and a.is_use ='Y'                                       ");
        query.getStringEqualQuery("a.comp_no", String.valueOf(map.get("compNo")));
    	
    	return getJdbcTemplate().queryForList(query.toString());
    } 
    
    

}