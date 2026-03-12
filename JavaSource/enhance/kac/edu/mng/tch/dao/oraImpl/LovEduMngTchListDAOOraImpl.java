package enhance.kac.edu.mng.tch.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.tch.dao.LovEduMngTchListDAO;
import enhance.kac.edu.mng.tch.dto.LovEduMngTchListDTO;

/**
 * 교관관리 - LOV dao
 * @author  hyosung
 * @version LovEduMngTchListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduMngTchListDAOTarget"
 * @spring.txbn id="lovEduMngTchListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduMngTchListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduMngTchListDAO
{
    public List findList(LovEduMngTchListDTO lovEduMngTchListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("      y.emp_id              AS eduTchEmpId            ");
        query.append("      ,y.emp_name           AS eduTchDesc             ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.description                           ");
        query.append("        FROM  TADEPT a                                ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = y.comp_no                   ");
        query.append("        AND   a.dept_id = y.dept_id                   ");
        query.append("      )                     AS eduTchDeptDesc         ");
        query.append("      ,SFACODE_TO_DESC(x.tch_type,'TCH_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')  AS tchTypeDesc ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.description                           ");
        query.append("        FROM  TAEDUEQTYPE a                           ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.edueqtype_id = x.edueqtype_id         ");
        query.append("      )                         AS eduEqTypeDesc      ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.print_desc                            ");
        query.append("        FROM  TAEDUEQTYPE a                           ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.edueqtype_id = x.edueqtype_id         ");
        query.append("      )                         AS eduEqTypePrintDesc ");
        query.append("      ,x.tch_type           AS tchType                ");
        query.append("      ,y.dept_id            AS eduTchDeptId           ");
        query.append("      ,x.edutch_id          AS eduTchId               ");
        query.append("FROM  TAEDUTCH x                                      ");
        query.append("      ,TAEMP y                                        ");
        query.append("WHERE 1=1                                             ");
        query.append("AND   x.comp_no = y.comp_no                           ");
        query.append("AND   x.emp_id = y.emp_id                             ");
        query.getAndQuery("x.is_use", "Y");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getLikeQuery("y.emp_name", lovEduMngTchListDTO.getEmpName());
        query.getLikeQuery("y.dept_id", lovEduMngTchListDTO.getDeptId());
        
        if(lovEduMngTchListDTO.getDeptDesc() != "" && !"".equals(lovEduMngTchListDTO.getDeptDesc()))
        {
            query.append("AND   y.dept_id IN (SELECT                      ");
            query.append("                          bb.dept_id            ");
            query.append("                    FROM  TADEPT bb             ");
            query.append("                    WHERE 1=1                   ");
            query.getAndQuery("bb.comp_no", conditionMap);
            query.getLikeQuery("bb.description", lovEduMngTchListDTO.getDeptDesc());
            query.append("                   )                            ");
        }
        
        if(String.valueOf(conditionMap.get("eduspecial_id")) != null && !"".equals(String.valueOf(conditionMap.get("eduspecial_id"))))
        {
            query.append("AND   x.edutch_id IN (SELECT                      ");
            query.append("                            aa.edutch_id          ");
            query.append("                      FROM  TAEDUSPECIALTCH aa    ");
            query.append("                      WHERE 1=1                   ");
            query.getAndQuery("aa.comp_no", conditionMap);
            query.getAndQuery("aa.eduspecial_id", conditionMap);
            query.append("                     )                            ");
        }
        if(String.valueOf(conditionMap.get("educert_id")) != null && !"".equals(String.valueOf(conditionMap.get("educert_id"))))
        {
            query.getAndQuery("x.educert_id", conditionMap);
            query.append("AND   x.tch_type = 'A02'      ");
        }
        query.append("ORDER BY y.emp_id                             ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}
