package enhance.kac.edu.mng.dept.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.dept.dao.LovEduDeptListDAO;
import enhance.kac.edu.mng.dept.dto.LovEduDeptListDTO;

/**
 * 교육부서 - LOV dao
 * @author  hyosung
 * @version LovEduDeptListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduDeptListDAOTarget"
 * @spring.txbn id="lovEduDeptListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduDeptListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduDeptListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEduDeptListDTO
     * @return List
     */
    public List findList(LovEduDeptListDTO lovEduDeptListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                         ");
        query.append("       x.edudept_id                id          ");
        query.append("       ,x.comp_no                  compNo      ");
        query.append("       ,x.edudept_id               eduDeptId   ");
        query.append("       ,x.edudept_no               eduDeptNo   ");
        query.append("       ,x.description              description ");
        query.append("       ,x.p_edudept_id             pEduDeptId  ");
        query.append("       ,x.remark                   remark      ");
        query.append("       ,MIN(LEVEL) OVER( ORDER BY edudept_no) AS minLvl       ");
        query.append("       ,LEVEL                                             ");
        query.append(" FROM TAEDUDEPT x                              ");
        query.append(" WHERE 1=1                                     ");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getLikeQuery("x.description", lovEduDeptListDTO.getDescription());
        query.append(" START WITH p_edudept_id = 0                                  ");
        query.append(" CONNECT BY PRIOR edudept_id = p_edudept_id                     ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    
    
   
}