package enhance.kac.edu.trplan.job.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trplan.job.dao.LovEduTrplanJobListDAO;
import enhance.kac.edu.trplan.job.dto.LovEduTrplanJobListDTO;

/**
 * LOV ���������Ʒ� dao
 * @author  hyosung
 * @version LovEduTrplanJobListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduTrplanJobListDAOTarget"
 * @spring.txbn id="lovEduTrplanJobListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduTrplanJobListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduTrplanJobListDAO
{
    public List findList(LovEduTrplanJobListDTO lovEduTrplanJobListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("      x.description             AS eduSpecialDesc     ");
        query.append("      ,x.edu_start_date         AS eduStartDate       ");
        query.append("      ,x.edu_end_date           AS eduEndDate         ");
        query.append("      ,(SELECT                                        ");
        query.append("              b.emp_name                              ");
        query.append("        FROM  TAEMP b                                 ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   b.comp_no = x.comp_no                   ");
        query.append("        AND   b.emp_id = x.emp_id                     ");
        query.append("      )                         AS empName            ");        
        query.append("      ,y.description            AS eduUserPlanDesc    ");
        query.append("      ,y.ehrd_sq_year           AS ehrdSqYear         ");
        query.append("      ,y.ehrd_sq_no             AS ehrdSqNo           ");
        query.append("      ,y.ehrd_sq_curm_nm        AS ehrdSqCurmNm       ");
        query.append("      ,y.result_start_date      AS ehrdStudyStartDate ");
        query.append("      ,y.result_end_date        AS ehrdStudyEndDate   ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.total_result                          ");
        query.append("        FROM  EHRD_VW_AI_EDU_USER a                   ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.crs_code = y.ehrd_crs_code            ");
        query.append("        AND   a.sq_year = y.ehrd_sq_year              ");
        query.append("        AND   a.sq_no = y.ehrd_sq_no                  ");
        query.append("        AND   a.crs_apply_code = y.ehrd_crs_apply_code");
        query.append("      )                         AS ehrdTotalResult    ");
        query.append("      ,(SELECT                                        ");
        query.append("              SFACODE_TO_DESC(a.graduate_state_code,'GRADUATE_STATE_CODE','SYS', '"+user.getCompNo()+"','"+user.getLangId()+"')	");
//        query.append("              CASE WHEN a.graduate_state_code = '02'  ");
//        query.append("                   THEN 'Y'                           ");
//        query.append("                   ELSE 'N'                           ");
//        query.append("              END                                     ");
        query.append("        FROM  EHRD_VW_AI_EDU_USER a                   ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.crs_code = y.ehrd_crs_code            ");
        query.append("        AND   a.sq_year = y.ehrd_sq_year              ");
        query.append("        AND   a.sq_no = y.ehrd_sq_no                  ");
        query.append("        AND   a.crs_apply_code = y.ehrd_crs_apply_code");
        query.append("      )                         AS ehrdFirstComplete  ");
        query.append("      ,''                       AS ehrdRaterName      ");
        query.append("      ,x.emp_id                 AS empId              ");
        query.append("      ,y.ehrd_crs_code          AS ehrdCrsCode        ");
        query.append("      ,x.eduuserplan_id         AS eduUserPlanId      ");
        query.append("      ,x.eduuserplansp_id       AS eduUserPlanSpId    ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId       ");
        query.append("FROM  TAEDUSPECIAL x                                  ");
        query.append("      ,TAEDUUSERPLAN y                                ");
        query.append("WHERE 1=1                                             ");
        query.append("AND   x.comp_no = y.comp_no(+)                        ");
        query.append("AND   x.eduuserplan_id = y.eduuserplan_id(+)          ");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getAndQuery("x.emp_id", conditionMap);
        query.getLikeQuery("x.description", lovEduTrplanJobListDTO.getEduSpecialDesc());
        query.getDateToDateQuery("x.edu_start_date", "x.edu_end_date", lovEduTrplanJobListDTO.getEduStartDate(), lovEduTrplanJobListDTO.getEduEndDate());
        query.append("ORDER BY x.eduspecial_id DESC                         ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}
