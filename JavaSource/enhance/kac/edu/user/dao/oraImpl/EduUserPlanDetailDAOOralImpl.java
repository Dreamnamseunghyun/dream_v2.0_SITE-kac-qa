package enhance.kac.edu.user.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.user.dao.EduUserPlanDetailDAO;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanDetailDTO;

/**
 * 개인별훈련계획 상세 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserPlanDetailDAOTarget"
 * @spring.txbn id="eduUserPlanDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduUserPlanDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduUserPlanDetailDAO
{
    public EduUserPlanDetailDTO findDetail(EduUserPlanCommonDTO eduUserPlanCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      (SELECT                                             ");
        query.append("             a.description                                ");
        query.append("       FROM  TADEPT a                                     ");
        query.append("       WHERE 1=1                                          ");
        query.append("       AND   a.comp_no = x.comp_no                        ");
        query.append("       AND   a.dept_id = (SELECT                          ");
        query.append("                                aa.dept_id                ");
        query.append("                          FROM  TAEMP aa                  ");
        query.append("                          WHERE 1=1                       ");
        query.append("                          AND   aa.comp_no = x.comp_no    ");
        query.append("                          AND   aa.emp_id = x.emp_id      ");
        query.append("                         )                                ");
        query.append("      )                         AS deptDesc               ");
        query.append("      ,(SELECT                                            ");
        query.append("              aa.emp_name                                 ");
        query.append("        FROM  TAEMP aa                                    ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   aa.comp_no = x.comp_no                      ");
        query.append("        AND   aa.emp_id = x.emp_id                        ");
        query.append("      )                         AS empName                ");
        query.append("      ,x.description            AS eduUserPlanDesc        ");
        query.append("      ,(SELECT                                            ");
        query.append("              a.description                               ");
        query.append("        FROM  TACDSYSD a                                  ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.list_type = 'EDUCRSLST_TYPE'              ");
        query.append("        AND   a.cdsysd_no = (SELECT                       ");
        query.append("                                   b.educrslst_type       ");
        query.append("                             FROM  TAEDUCRSLST b          ");
        query.append("                             WHERE 1=1                    ");
        query.append("                             AND   b.comp_no = x.comp_no  ");
        query.append("                             AND   b.educrslst_id = x.educrslst_id        ");
        query.append("                            )                             ");
        query.append("      )                         AS eduCrslstTypeDesc      ");
        query.append("      ,(SELECT                                            ");
        query.append("              b.description                               ");
        query.append("        FROM  TAEDUCRSLST b                               ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   b.comp_no = x.comp_no                       ");
        query.append("        AND   b.educrslst_id = x.educrslst_id             ");
        query.append("      )                         AS eduCrslstDesc          ");
        query.append("      ,SFACODE_TO_DESC(x.edu_status,'EDU_PLAN_STATUS','SYS','','"+user.getLangId()+"')    AS eduStatusDesc");
        query.append("      ,x.plan_start_date        AS planStartDate          ");
        query.append("      ,x.plan_end_date          AS planEndDate            ");
        query.append("      ,x.result_start_date      AS resultStartDate        ");
        query.append("      ,x.result_end_date        AS resultEndDate          ");
        query.append("      ,x.ehrd_sq_curm_nm        AS ehrdSqCurmNm           ");
        query.append("      ,x.ehrd_crs_code          AS ehrdCrsCode            ");
        query.append("      ,x.ehrd_sq_year           AS ehrdSqYear             ");
        query.append("      ,x.ehrd_sq_no             AS ehrdSqNo               ");
        query.append("      ,x.ehrd_crs_apply_code    AS ehrdCrsApplyCode       ");
        query.append("      ,x.emp_id                 AS empId                  ");
        query.append("      ,(SELECT                                            ");
        query.append("              b.educrslst_type                            ");
        query.append("        FROM  TAEDUCRSLST b                               ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   b.comp_no = x.comp_no                       ");
        query.append("        AND   b.educrslst_id = x.educrslst_id             ");
        query.append("      )                         AS eduCrslstType          ");
        query.append("      ,x.educrslst_id           AS eduCrslstId            ");
        query.append("      ,x.edu_status             AS eduStatus              ");
        query.append("      ,x.eduuserplan_id         AS eduUserPlanId          ");
        query.append("FROM  TAEDUUSERPLAN x                                     ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduuserplan_id", eduUserPlanCommonDTO.getEduUserPlanId());
        
        EduUserPlanDetailDTO eduUserPlanDetailDTO = 
        		(EduUserPlanDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduUserPlanDetailDTO()));
        
        return eduUserPlanDetailDTO;
    }
    
    public int insertDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
    	String compNo = loginUser.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUUSERPLAN (   ");
        query.append("    comp_no                   ");
        query.append("    ,eduuserplan_id           ");
        query.append("    ,emp_id                   ");
        query.append("    ,educrslst_id             ");
        query.append("    ,plan_start_date          ");
        query.append("    ,plan_end_date            ");
        query.append("    ,result_start_date        ");
        query.append("    ,result_end_date          ");
        query.append("    ,edu_status               ");
        query.append("    ,description              ");
        query.append("    ,ehrd_sq_curm_nm          ");
        query.append("    ,ehrd_crs_code            ");
        query.append("    ,ehrd_sq_year             ");
        query.append("    ,ehrd_sq_no               ");
        query.append("    ,ehrd_crs_apply_code      ");
        query.append(") VALUES (                    ");
        query.append("    ?                         ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append(")                             ");

        objects = new Object[] {
                compNo
                ,eduUserPlanDetailDTO.getEduUserPlanId()
                ,eduUserPlanDetailDTO.getEmpId()
                ,eduUserPlanDetailDTO.getEduCrslstId()
                ,eduUserPlanDetailDTO.getPlanStartDate()
                ,eduUserPlanDetailDTO.getPlanEndDate()
                ,eduUserPlanDetailDTO.getResultStartDate().replaceAll("-", "")
                ,eduUserPlanDetailDTO.getResultEndDate().replaceAll("-", "")
                ,eduUserPlanDetailDTO.getEduStatus()
                ,eduUserPlanDetailDTO.getEduUserPlanDesc()
                ,eduUserPlanDetailDTO.getEhrdSqCurmNm()
                ,eduUserPlanDetailDTO.getEhrdCrsCode()
                ,eduUserPlanDetailDTO.getEhrdSqYear()
                ,eduUserPlanDetailDTO.getEhrdSqNo()
                ,eduUserPlanDetailDTO.getEhrdCrsApplyCode()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                                ");
        query.append("      TAEDUUSERPLAN                   ");
        query.append("SET                                   ");
        query.append("      emp_id                = ?       ");
        query.append("      ,educrslst_id         = ?       ");
        query.append("      ,plan_start_date      = ?       ");
        query.append("      ,plan_end_date        = ?       ");
        query.append("      ,result_start_date    = ?       ");
        query.append("      ,result_end_date      = ?       ");
        query.append("      ,edu_status           = ?       ");
        query.append("      ,description          = ?       ");
        query.append("      ,ehrd_sq_curm_nm      = ?       ");
        query.append("      ,ehrd_crs_code        = ?       ");
        query.append("      ,ehrd_sq_year         = ?       ");
        query.append("      ,ehrd_sq_no           = ?       ");
        query.append("    	,ehrd_crs_apply_code  =	?	    ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   eduuserplan_id        = ?       ");
        
        Object[] objects = new Object[] {
                 eduUserPlanDetailDTO.getEmpId()
                ,eduUserPlanDetailDTO.getEduCrslstId()
                ,eduUserPlanDetailDTO.getPlanStartDate()
                ,eduUserPlanDetailDTO.getPlanEndDate()
                ,eduUserPlanDetailDTO.getResultStartDate().replaceAll("-", "")
                ,eduUserPlanDetailDTO.getResultEndDate().replaceAll("-", "")
                ,eduUserPlanDetailDTO.getEduStatus()
                ,eduUserPlanDetailDTO.getEduUserPlanDesc()
                ,eduUserPlanDetailDTO.getEhrdSqCurmNm()
                ,eduUserPlanDetailDTO.getEhrdCrsCode()
                ,eduUserPlanDetailDTO.getEhrdSqYear()
                ,eduUserPlanDetailDTO.getEhrdSqNo()
                ,eduUserPlanDetailDTO.getEhrdCrsApplyCode()
                ,compNo
                ,eduUserPlanDetailDTO.getEduUserPlanId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int eduMDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("BEGIN                                                             ");
        query.append("SP_EDU_CERT_EXPDATE(                                              ");
        query.append("                  '"+loginUser.getCompNo()+"'                     ");
        query.append("                 ,'"+eduUserPlanDetailDTO.getEmpId()+"'           ");
        query.append("                 ,'"+eduUserPlanDetailDTO.getEduCrslstId()+"'     ");
        query.append("                 ,'"+eduUserPlanDetailDTO.getResultEndDate().replaceAll("-", "")+"'     ");
        query.append("                 );                                               ");
        query.append("END;                                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
}
