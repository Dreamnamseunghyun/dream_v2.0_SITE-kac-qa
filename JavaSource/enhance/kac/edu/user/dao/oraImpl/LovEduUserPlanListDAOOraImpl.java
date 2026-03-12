package enhance.kac.edu.user.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.user.dao.LovEduUserPlanListDAO;
import enhance.kac.edu.user.dto.LovEduUserPlanListDTO;

/**
 * LOV 초기교육완료목록 dao
 * @author  hyosung
 * @version LovEduUserPlanListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduUserPlanListDAOTarget"
 * @spring.txbn id="lovEduUserPlanListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduUserPlanListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduUserPlanListDAO
{
    public List findList(LovEduUserPlanListDTO lovEduUserPlanListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("      x.description         AS eduUserPlanDesc    ");
        query.append("      ,x.result_start_date  AS resultStartDate    ");
        query.append("      ,x.result_end_date    AS resultEndDate      ");
        query.append("      ,x.ehrd_sq_year       AS ehrdSqYear         ");
        query.append("      ,x.ehrd_sq_no         AS ehrdSqNo           ");
        query.append("      ,x.ehrd_sq_curm_nm    AS ehrdSqCurmNm       ");
        query.append("      ,x.eduuserplan_id     AS eduUserPlanId      ");
        query.append("FROM  TAEDUUSERPLAN x                             ");
        query.append("      ,TAEDUCRSLST y                              ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.comp_no = y.comp_no                       ");
        query.append("AND   x.educrslst_id = y.educrslst_id             ");
        //B:초기교육 L:정기교육 M:직무교육
        if(!"".equals(String.valueOf(conditionMap.get("educrslst_type"))) && String.valueOf(conditionMap.get("educrslst_type")) != null)
        {
            String eduCrslstType = String.valueOf(conditionMap.get("educrslst_type"));
            if("B".equals(eduCrslstType) || "B".equals(eduCrslstType))
            {
                query.append("AND   x.edu_status IN ('C', 'D')                  ");
                query.append("AND   y.educrslst_type = 'B'                      ");
            }
            else if("M".equals(eduCrslstType) || "M".equals(eduCrslstType))
            {
                query.append("AND   x.edu_status NOT IN ('C', 'D')              ");
                query.append("AND   y.educrslst_type = 'M'                      ");
                query.getAndQuery("x.emp_id", conditionMap);
            }
        }
        
        query.getAndQuery("x.comp_no", conditionMap);
        query.getLikeQuery("x.description", lovEduUserPlanListDTO.getEduUserPlanDesc());
        query.getDateToDateQuery("x.result_start_date", "x.result_end_date", lovEduUserPlanListDTO.getResultStartDate(), lovEduUserPlanListDTO.getResultEndDate());
        query.append("ORDER BY x.eduuserplan_id DESC                    ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}
