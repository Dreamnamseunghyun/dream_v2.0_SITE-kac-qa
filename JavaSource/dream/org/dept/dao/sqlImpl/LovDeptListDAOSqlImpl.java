package dream.org.dept.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.org.dept.dao.LovDeptListDAO;
import dream.org.dept.dto.LovDeptListDTO;

/**
 * 부서검색 팝업
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovDeptListDAOTarget"
 * @spring.txbn id="lovDeptListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovDeptListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovDeptListDAO
{
    /**
     * 자재 검색
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovDeptListDTO
     * @param loginUser
     * @return
     */
    public List findDeptList(LovDeptListDTO lovDeptListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("       x.dept_id              AS ID,					");
        query.append("       x.dept_id              AS DEPTID,				");
        query.append("       x.p_dept_id            AS PDEPTID,				");
        query.append("       x.dept_no              AS DEPTNO,				");
        query.append("		 ''                     AS SEQNO,               ");
        query.append("       x.description          AS DEPTDESC,			");
        query.append("       MIN(y.LVL) OVER( ORDER BY ISNULL(x.ord_no, '99999999')) AS MINLVL,		");
        query.append("       y.LVL 					AS LEVEL,				");
        query.append("       x.dept_categ 			AS DEPTCATEG,			");
        query.append("       x.is_lowest_lvl 		AS ISLOWESTLVL			");
        query.append("FROM   TADEPT	x										");
        query.append("		 ,(SELECT * FROM dbo.SFADEPT_ALL('"+loginUser.getCompNo()+"','0')) y	");
        query.append("WHERE 1=1												");
        query.append("AND 	x.dept_id = y.dept_id							");
        query.append("AND 	x.is_use = 'Y'  								");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.dept_categ", lovDeptListDTO.getCodeType());
        query.getAndQuery("x.dept_no", lovDeptListDTO.getDeptNo());
        query.getLikeQuery("x.description", lovDeptListDTO.getDeptDesc());
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findDeptAcList(LovDeptListDTO lovDeptListDTO, User user, Map<String, String> columnMap,
			Map<String, String> conditionMap) {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
    	query.append("SELECT                                                    				");
    	query.append("       x.dept_id 		AS ID,                        						");
    	query.append("       x.dept_id   	AS DEPT_ID,                         				");
    	query.append("       x.p_dept_id  	AS P_DEPT_ID,                            			");
    	query.append("       dept_no     	AS DEPT_NO,                       					");
    	query.append("       ROW_NUMBER() OVER (ORDER by y.lvl, x.ord_no)  AS SEQNO,    		");
    	query.append("       description    AS DESCRIPTION,                                     ");
    	query.append("       MIN(y.LVL) OVER( ORDER BY ISNULL(x.ord_no, '99999999')) AS MINLVL,	");
    	query.append("       y.lvl as LEVEL,                                            		");
    	query.append("       dept_categ     AS DEPT_CATEG,                                      ");
    	query.append("       is_lowest_lvl  AS IS_LOWEST_LVL                           			");
    	query.append("FROM   TADEPT x, (SELECT * FROM dbo.SFADEPT_ALL('"+user.getCompNo()+"','0')) y  ");
    	query.append("WHERE  x.dept_id = y.dept_id                                     			");
        query.append("  AND  is_use = 'Y'  														");

        query.getAndQuery("is_use", conditionMap);

        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.dept_categ", lovDeptListDTO.getCodeType());
        query.getAndQuery("x.dept_no", lovDeptListDTO.getDeptNo());
        query.getLikeQuery("x.description", lovDeptListDTO.getDeptDesc());
        
        return getJdbcTemplate().queryForList(query.toString());
    }

	
}