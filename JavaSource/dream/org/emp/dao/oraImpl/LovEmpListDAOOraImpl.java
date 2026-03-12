package dream.org.emp.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class LovEmpListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEmpListDAO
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
        QueryBuffer query = new QueryBuffer();
        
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
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("       emp_id                            			");
        query.append("      ,emp_no                            			");
        query.append("      ,emp_name                        			");
        query.append("      ,dept_id                          			");
        query.append("      ,(SELECT description                       	");
        query.append("          FROM TADEPT                             ");
        query.append("         WHERE comp_no = x.comp_no                ");
        query.append("           AND dept_id = x.dept_id) AS deptDesc	");
        query.append("      ,grade                                		");
        query.append("      ,position                        			");
        query.append("      ,is_join                            		");
        query.append("      ,join_date                        			");
		query.append("      ,m_phone                                    ");
		query.append("      ,occ_affil                                  ");
		query.append("      ,occ_group                                  ");
		query.append("		,(SELECT a.eqloc_id 													");
        query.append("			FROM TAEDUWORKTABLE a  												");
        query.append("    		  INNER JOIN TADAILYWORKTABLE b ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id  ");
        query.append(" 		   WHERE b.emp_id = x.emp_id  											");
        query.append(" 			 AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')						");
        query.append(" 		 	 AND b.comp_no = x.comp_no)								eqLocId		");
        query.append("		,(SELECT c.full_desc 													");
        query.append("			FROM TAEDUWORKTABLE a  												");
        query.append("    		  	INNER JOIN TADAILYWORKTABLE b ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id  ");
        query.append("			 	INNER JOIN TAEQLOC c ON a.comp_no = c.comp_no AND a.eqloc_id = c.eqloc_id					");
        query.append(" 		   WHERE b.emp_id = x.emp_id  											");
        query.append(" 	 	 	 AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')		 				");
        query.append(" 	 	 	 AND b.comp_no = x.comp_no)							eqLocDesc 		");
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