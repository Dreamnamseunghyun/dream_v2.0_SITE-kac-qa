package dream.org.dept.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class LovDeptListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovDeptListDAO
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
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT													");
        query.append("       dept_id                AS id,						");
        query.append("       dept_id                AS deptId,					");
        query.append("       p_dept_id              AS pDeptId,					");
        query.append("       dept_no                AS deptNo,					");
        query.append("		 ''                     AS seqNo,                   ");
        query.append("       description            AS deptDesc,				");
        query.append("       MIN(LEVEL) OVER( ORDER BY ord_no) AS minLvl,		");
        query.append("       LEVEL,												");
        query.append("       dept_categ deptCateg,								");
        query.append("       is_lowest_lvl isLowestLvl							");
        query.append("FROM   TADEPT												");
        query.append("WHERE 1=1													");
        query.append("    AND is_use = 'Y'  									");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        query.getAndQuery("dept_categ", lovDeptListDTO.getCodeType());
        query.getAndQuery("dept_no", lovDeptListDTO.getDeptNo());
        query.getLikeQuery("description", lovDeptListDTO.getDeptDesc());
        
        if(!"".equals(lovDeptListDTO.getExtCode1()))
        {
        	query.append("  AND  comp_no  ='"+ lovDeptListDTO.getExtCode1()+"'	");
        }  
        
//        String deptStr = "0";
//        String deptCol = "p_dept_id";
//        if(lovDeptListDTO.getDeptNo()==null||"".equals(lovDeptListDTO.getDeptNo())){
//        	if(lovDeptListDTO.getDeptDesc()!=null&&!"".equals(lovDeptListDTO.getDeptDesc())){
//        		deptStr = lovDeptListDTO.getDeptDesc();
//            	deptCol = "description";
//        	}
//        }else{
//        	deptStr = lovDeptListDTO.getDeptNo();
//        	deptCol = "dept_no";
//        }
        
        query.append(" START WITH p_dept_id = 0									");
        query.append(" CONNECT BY PRIOR dept_id = p_dept_id						");
//        query.append(" order by dept_no                     					");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findDeptAcList(LovDeptListDTO lovDeptListDTO, User user, Map<String, String> columnMap,
			Map<String, String> conditionMap) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT													");
        query.append("       dept_id                AS id,						");
        query.append("       dept_id                ,							");
        query.append("       p_dept_id              ,							");
        query.append("       dept_no                ,							");
        query.append("		 ''                     AS seqNo,                   ");
        query.append("       description            ,							");
        query.append("       MIN(LEVEL) OVER( ORDER BY ord_no) AS minLvl,		");
        query.append("       LEVEL,												");
        query.append("       dept_categ ,										");
        query.append("       is_lowest_lvl 							");
        query.append("FROM   TADEPT												");
        query.append("WHERE 1=1													");
        query.append("    and is_use = 'Y'  									");
        query.getAndQuery("comp_no", conditionMap);
        query.getAndQuery("is_use", conditionMap);

        query.getAndQuery("dept_categ", lovDeptListDTO.getCodeType());
        query.getAndQuery("dept_no", lovDeptListDTO.getDeptNo());
        query.getLikeQuery("description", lovDeptListDTO.getDeptDesc());

        query.append(" START WITH p_dept_id = 0									");
        query.append(" CONNECT BY PRIOR dept_id = p_dept_id						");
//        query.append(" order by dept_no                     					");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

}