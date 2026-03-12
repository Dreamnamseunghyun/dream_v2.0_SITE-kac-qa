package enhance.kac.edu.user.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.user.dao.EduUserPlanContDetailDAO;
import enhance.kac.edu.user.dto.EduUserPlanContCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanContDetailDTO;

/**
 * 개인별훈련교과목 상세 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserPlanContDetailDAOTarget"
 * @spring.txbn id="eduUserPlanContDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduUserPlanContDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduUserPlanContDetailDAO
{
    public EduUserPlanContDetailDTO findDetail(EduUserPlanContCommonDTO eduUserPlanContCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      x.description         AS description        ");
        query.append("      ,x.edu_place          AS eduPlace           ");
        query.append("      ,(SELECT                                    ");
        query.append("              aa.emp_name                         ");
        query.append("        FROM  TAEMP aa                            ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   aa.comp_no = x.comp_no              ");
        query.append("        AND   aa.emp_id = x.inst_emp_id           ");
        query.append("      )                     AS instEmpName        ");
        query.append("      ,x.edu_contents       AS eduContents        ");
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
        query.getAndQuery("x.eduuserplancont_id", eduUserPlanContCommonDTO.getEduUserPlanContId());
        
        EduUserPlanContDetailDTO eduUserPlanContDetailDTO = 
        		(EduUserPlanContDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduUserPlanContDetailDTO()));
        
        return eduUserPlanContDetailDTO;
    }
    
    public int insertDetail(EduUserPlanContDetailDTO eduUserPlanContDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
    	String compNo = loginUser.getCompNo();
        Object[] objects = null;

        query.append("INSERT INTO TAEDUUSERPLANCONT (   ");
        query.append("    comp_no                       ");
        query.append("    ,eduuserplancont_id           ");
        query.append("    ,eduuserplan_id               ");
        query.append("    ,description                  ");
        query.append("    ,edu_place                    ");
        query.append("    ,inst_emp_id                  ");
        query.append("    ,edu_contents                 ");
        query.append("    ,edu_start_date               ");
        query.append("    ,edu_start_time               ");
        query.append("    ,edu_end_date                 ");
        query.append("    ,edu_end_time                 ");
        query.append("    ,total_score                  ");
        query.append("    ,pass_score                   ");
        query.append("    ,user_score                   ");
        query.append("    ,eval_result                  ");
        query.append("    ,remark                       ");
        query.append(") VALUES (                        ");
        query.append("    ?                             ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append(")                                 ");
        
        objects = new Object[] {
                compNo
                ,eduUserPlanContDetailDTO.getEduUserPlanContId()
                ,eduUserPlanContDetailDTO.getEduUserPlanId()
                ,eduUserPlanContDetailDTO.getDescription()
                ,eduUserPlanContDetailDTO.getEduPlace()
                ,eduUserPlanContDetailDTO.getInstEmpId()
                ,eduUserPlanContDetailDTO.getEduContents()
                ,eduUserPlanContDetailDTO.getEduStartDate()
                ,eduUserPlanContDetailDTO.getEduStartTime()
                ,eduUserPlanContDetailDTO.getEduEndDate()
                ,eduUserPlanContDetailDTO.getEduEndTime()
                ,eduUserPlanContDetailDTO.getTotalScore()
                ,eduUserPlanContDetailDTO.getPassScore()
                ,eduUserPlanContDetailDTO.getUserScore()
                ,eduUserPlanContDetailDTO.getEvalResult()
                ,eduUserPlanContDetailDTO.getRemark()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduUserPlanContDetailDTO eduUserPlanContDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                                ");
        query.append("      TAEDUUSERPLANCONT               ");
        query.append("SET                                   ");
        query.append("      description           = ?       ");
        query.append("      ,edu_place            = ?       ");
        query.append("      ,inst_emp_id          = ?       ");
        query.append("      ,edu_contents         = ?       ");
        query.append("      ,edu_start_date       = ?       ");
        query.append("      ,edu_start_time       = ?       ");
        query.append("      ,edu_end_date         = ?       ");
        query.append("      ,edu_end_time         = ?       ");
        query.append("      ,total_score          = ?       ");
        query.append("      ,pass_score           = ?       ");
        query.append("      ,user_score           = ?       ");
        query.append("      ,eval_result          = ?       ");
        query.append("      ,remark               = ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   eduuserplancont_id    = ?       ");
        
        Object[] objects = new Object[] {
                 eduUserPlanContDetailDTO.getDescription()
                ,eduUserPlanContDetailDTO.getEduPlace()
                ,eduUserPlanContDetailDTO.getInstEmpId()
                ,eduUserPlanContDetailDTO.getEduContents()
                ,eduUserPlanContDetailDTO.getEduStartDate()
                ,eduUserPlanContDetailDTO.getEduStartTime()
                ,eduUserPlanContDetailDTO.getEduEndDate()
                ,eduUserPlanContDetailDTO.getEduEndTime()
                ,eduUserPlanContDetailDTO.getTotalScore()
                ,eduUserPlanContDetailDTO.getPassScore()
                ,eduUserPlanContDetailDTO.getUserScore()
                ,eduUserPlanContDetailDTO.getEvalResult()
                ,eduUserPlanContDetailDTO.getRemark()
                ,compNo
                ,eduUserPlanContDetailDTO.getEduUserPlanContId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}