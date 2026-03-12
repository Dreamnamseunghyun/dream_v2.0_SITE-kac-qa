package enhance.kac.edu.mng.prof.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.prof.dao.LovEduMngProfListDAO;
import enhance.kac.edu.mng.prof.dto.LovEduMngProfListDTO;

/**
 * 교수관리 - LOV dao
 * @author  hyosung
 * @version LovEduMngProfListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduMngProfListDAOTarget"
 * @spring.txbn id="lovEduMngProfListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduMngProfListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduMngProfListDAO
{
    public List findList(LovEduMngProfListDTO lovEduMngProfListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("      y.emp_id              AS eduProfEmpId   ");
        query.append("      ,y.emp_name           AS eduProfDesc    ");
        query.append("      ,(SELECT                                ");
        query.append("              a.description                   ");
        query.append("        FROM  TADEPT a                        ");
        query.append("        WHERE 1=1                             ");
        query.append("        AND   a.comp_no = y.comp_no           ");
        query.append("        AND   a.dept_id = y.dept_id           ");
        query.append("      )                     AS eduProfDeptDesc");
        query.append("      ,(SELECT                                ");
        query.append("              b.description                   ");
        query.append("        FROM  TAEDUDEPT b                     ");
        query.append("        WHERE 1=1                             ");
        query.append("        AND   b.comp_no = x.comp_no           ");
        query.append("        AND   b.edudept_id = x.edudept_id     ");
        query.append("        AND   b.is_use = 'Y'                  ");
        query.append("      )                     AS eduDeptDesc    ");
        query.append("      ,y.dept_id            AS eduProfDeptId  ");
        query.append("      ,x.edudept_id         AS eduDeptId      ");
        query.append("      ,x.eduprof_id         AS eduProfId      ");
        query.append("FROM  TAEDUPROF x                             ");
        query.append("      ,TAEMP y                                ");
        query.append("WHERE 1=1                                     ");
        query.append("AND   x.comp_no = y.comp_no                   ");
        query.append("AND   x.emp_id = y.emp_id                     ");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getLikeQuery("y.emp_name", lovEduMngProfListDTO.getEmpName());
        query.append("ORDER BY y.emp_id                             ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}
