package dream.org.emp.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.org.emp.dao.LovEmpListDAO;
import dream.org.emp.dto.LovEmpListDTO;

/**
 * 사원검색 팝업
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovEmpListDAOTarget"
 * @spring.txbn id="lovEmpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEmpListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovEmpListDAO
{
    /**
     * 검색
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEmpListDTO
     * @param loginUser
     * @return
     */
    public List findEmpList(LovEmpListDTO lovEmpListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                            ");
        query.append("       emp_id                AS empId             ");
        query.append("       ,emp_no               AS empNo             ");
        query.append("       ,emp_name             AS empName           ");
        query.append("       ,dept_id              AS deptId            ");
        query.append("       ,(SELECT description                       ");
        query.append("          FROM TADEPT                             ");
        query.append("         WHERE comp_no = x.comp_no                ");
        query.append("           AND dept_id = x.dept_id) AS deptDesc	");
        query.append("FROM   TAEMP x							        ");
        query.append("WHERE 1=1									        ");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        query.getLikeQuery("emp_no", lovEmpListDTO.getEmpNo());
        query.getLikeQuery("emp_name", lovEmpListDTO.getEmpName());
      //부서
        query.getDeptLevelQuery("x.dept_id", lovEmpListDTO.getDeptId(), lovEmpListDTO.getDeptDesc(), loginUser.getCompNo());

        query.append("ORDER by emp_id                                   ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

	@Override
	public List findEmpAcList(LovEmpListDTO lovEmpListDTO, User user, Map<String, String> conditionMap) {
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                            ");
        query.append("       emp_id                emp_id             	");
        query.append("       ,emp_no               emp_no             	");
        query.append("       ,emp_name             emp_name           	");
        query.append("       ,dept_id              dept_id            	");
        query.append("       ,grade                grade                ");
        query.append("       ,(SELECT description                       ");
        query.append("          FROM TADEPT                             ");
        query.append("         WHERE comp_no = x.comp_no                ");
        query.append("           AND dept_id = x.dept_id) AS deptDesc	");
        query.append("FROM   TAEMP x							        ");
        query.append("WHERE 1=1									        ");
        if(conditionMap.containsKey("comp_no")) {
            query.getAndQuery("comp_no", conditionMap);
        }
        else {
            query.getAndQuery("comp_no", user.getCompNo());
        }
        query.getAndQuery("is_join", conditionMap);
        query.getLikeQuery("emp_no", lovEmpListDTO.getEmpNo());
        query.getLikeQuery("emp_name", lovEmpListDTO.getEmpName());
        //부서
        query.getDeptLevelQuery("x.dept_id", lovEmpListDTO.getDeptId(), lovEmpListDTO.getDeptDesc(), user.getCompNo());

        query.append("ORDER by emp_id                                   ");
        
        return getJdbcTemplate().queryForList(query.toString());
	}
}