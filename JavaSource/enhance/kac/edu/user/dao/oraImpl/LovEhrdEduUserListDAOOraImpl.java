package enhance.kac.edu.user.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.user.dao.LovEhrdEduUserListDAO;
import enhance.kac.edu.user.dto.LovEhrdEduUserListDTO;

/**
 * LOV EHRD Edu User dao
 * @author  hyosung
 * @version LovEhrdEduUserListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEhrdEduUserListDAOTarget"
 * @spring.txbn id="lovEhrdEduUserListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEhrdEduUserListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEhrdEduUserListDAO
{
    public List findList(LovEhrdEduUserListDTO lovEhrdEduUserListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("      x.crs_code            AS ehrdCrsCode        ");
        query.append("      ,x.sq_year            AS ehrdSqYear         ");
        query.append("      ,x.sq_no              AS ehrdSqNo           ");
        query.append("      ,y.crs_apply_code	  AS ehrdCrsApplyCode   ");
        query.append("      ,x.sq_curm_nm         AS ehrdSqCurmNm       ");
        query.append("      ,x.study_start_date   AS ehrdStudyStartDate ");
        query.append("      ,x.study_end_date     AS ehrdStudyEndDate   ");
        query.append("      ,SFACODE_TO_DESC((CASE WHEN y.graduate_state_code = '02'    ");
        query.append("            THEN 'C'                                              ");
        query.append("            ELSE 'A'                                              ");
        query.append("       END                                                        ");
        query.append("      ),'EDU_PLAN_STATUS','SYS','"+user.getCompNo()+"','ko')    studyCompleteDesc  ");
        query.append("      ,CASE WHEN y.graduate_state_code = '02'     ");
        query.append("            THEN 'C'                              ");
        query.append("            ELSE 'A'                              ");
        query.append("       END                  AS studyComplete      ");
//        query.append("FROM  EHRD_VW_AI_EDU_USER x                       ");
        query.append("FROM EHRD_VW_CRS x INNER JOIN EHRD_VW_AI_EDU_USER y ");
        query.append("    ON x.crs_code = y.crs_code AND x.sq_year = y.sq_year AND x.sq_no = y.sq_no ");
        query.append("WHERE 1=1                                         ");
        if(conditionMap != null)
        {
            query.append("AND   TO_CHAR(y.user_no) IN (SELECT            ");
            //test 계정의 user_no가 EHRD에 존재하지 않고 문자로 되어 있어서 추후 정리가 다되면 지우고 user_no만
//            query.append("                          CASE WHEN a.user_no = 'DEVELOPER' THEN '13071' ELSE a.user_no END AS user_no");
            query.append("                          a.user_no   ");
            query.append("                    FROM  TAUSER a    ");
            query.append("                    WHERE 1=1         ");
            query.append("                    AND   a.comp_no = '" + user.getCompNo() + "'");
            query.getAndQuery("a.emp_id", conditionMap);
            query.append("                   )                  ");
        }
        query.getLikeQuery("x.sq_curm_nm", lovEhrdEduUserListDTO.getEhrdSqCurmNm());
        query.append("GROUP BY x.crs_code, x.sq_year, x.sq_no, y.crs_apply_code, x.sq_curm_nm, x.study_start_date, x.study_end_date, y.graduate_state_code       ");
        query.append("ORDER BY x.sq_year DESC, x.crs_code, x.sq_no      ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}
