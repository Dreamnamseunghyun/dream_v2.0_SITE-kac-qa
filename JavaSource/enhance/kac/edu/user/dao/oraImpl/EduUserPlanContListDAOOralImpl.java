package enhance.kac.edu.user.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.user.dao.EduUserPlanContListDAO;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;

/**
 * 개인별훈련교과목 목록 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduUserPlanContListDAOTarget"
 * @spring.txbn id="eduUserPlanContListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduUserPlanContListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduUserPlanContListDAO
{
    public List findList(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      ''                    AS isDelCheck         ");
        query.append("      ,''                   AS seqNo              ");
        query.append("      ,x.description        AS description        ");
        query.append("      ,x.edu_place          AS eduPlace           ");
        query.append("      ,(SELECT                                    ");
        query.append("              aa.emp_name                         ");
        query.append("        FROM  TAEMP aa                            ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   aa.comp_no = x.comp_no              ");
        query.append("        AND   aa.emp_id = x.inst_emp_id           ");
        query.append("      )                     AS instEmpName        ");
        query.append("      ,x.edu_start_date     AS eduStartDate       ");
        query.append("      ,x.edu_start_time     AS eduStartTime       ");
        query.append("      ,x.edu_end_date       AS eduEndDate         ");
        query.append("      ,x.edu_end_time       AS eduEndTime         ");
        query.append("      ,x.total_score        AS totalScore         ");
        query.append("      ,x.pass_score         AS passScore          ");
        query.append("      ,x.user_score         AS userScore          ");
        query.append("      ,SFACODE_TO_DESC(x.eval_result,'EDU_EVAL_RESULT','SYS','','"+user.getLangId()+"')    AS evalResultDesc  ");
        query.append("      ,x.inst_emp_id        AS instEmpId          ");
        query.append("      ,x.eval_result        AS evalResult         ");
        query.append("      ,x.eduuserplan_id     AS eduUserPlanId      ");
        query.append("      ,x.eduuserplancont_id AS eduUserPlanContId  ");
        query.append("FROM  TAEDUUSERPLANCONT x                         ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduuserplan_id", eduUserPlanCommonDTO.getEduUserPlanId()); 
        query.getOrderByQuery("x.eduuserplancont_id", eduUserPlanCommonDTO.getOrderBy(), eduUserPlanCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduUserPlanCommonDTO.getIsLoadMaxCount(),eduUserPlanCommonDTO.getFirstRow()));
    }
    
    public String findTotalCount(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduUserPlanCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM  TAEDUUSERPLANCONT x                                 ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduuserplan_id", eduUserPlanCommonDTO.getEduUserPlanId()); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    public int deleteList(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAEDUUSERPLANCONT                  ");
        query.append("WHERE  1=1                                     ");
        query.append("AND    comp_no               =   '"+compNo+"'  ");
        query.append("AND    eduuserplancont_id    =   '"+id+"'      ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;
    }
}