package enhance.kac.edu.treval.job.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.treval.job.dao.EduTrevalJobDetailDAO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobDetailDTO;

/**
 * ���������ƷýǱ� - �� dao
 * 
 * @author hyosung
 * @version $Id: EduTrevalJobDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduTrevalJobDetailDAOTarget"
 * @spring.txbn id="eduTrevalJobDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrevalJobDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrevalJobDetailDAO
{
    public EduTrevalJobDetailDTO findDetail(EduTrevalJobCommonDTO eduTrevalJobCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                        ");
        query.append("      (SELECT                                                                                 ");
        query.append("             a.description                                                                    ");
        query.append("       FROM  TADEPT a                                                                         ");
        query.append("       WHERE 1=1                                                                              ");
        query.append("       AND   a.comp_no = x.comp_no                                                            ");
        query.append("       AND   a.dept_id = (SELECT                                                              ");
        query.append("                                aa.dept_id                                                    ");
        query.append("                          FROM  TAEMP aa                                                      ");
        query.append("                          WHERE 1=1                                                           ");
        query.append("                          AND   aa.comp_no = x.comp_no                                        ");
        query.append("                          AND   aa.emp_id = x.emp_id                                          ");
        query.append("                         )                                                                    ");
        query.append("      )                         AS deptDesc                                                   ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              b.emp_name                                                                      ");
        query.append("        FROM  TAEMP b                                                                         ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   b.comp_no = x.comp_no                                                           ");
        query.append("        AND   b.emp_id = x.emp_id                                                             ");
        query.append("      )                         AS empName                                                    ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              c.description                                                                   ");
        query.append("        FROM  TAEDUUSERPLAN c                                                                 ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   c.comp_no = y.comp_no                                                           ");
        query.append("        AND   c.eduuserplan_id = y.eduuserplan_id                                             ");
        query.append("      )                         AS eduFirstDesc                                               ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              c.result_start_date                                                             ");
        query.append("        FROM  TAEDUUSERPLAN c                                                                 ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   c.comp_no = y.comp_no                                                           ");
        query.append("        AND   c.eduuserplan_id = y.eduuserplan_id                                             ");
        query.append("      )                         AS eduFirstStartDate                                          ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              c.result_end_date                                                               ");
        query.append("        FROM  TAEDUUSERPLAN c                                                                 ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   c.comp_no = y.comp_no                                                           ");
        query.append("        AND   c.eduuserplan_id = y.eduuserplan_id                                             ");
        query.append("      )                         AS eduFirstEndDate                                            ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              d.total_result		                                                            ");
        query.append("        FROM  EHRD_VW_AI_EDU_USER d                                                           ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   (d.crs_code, d.sq_year, d.sq_no, d.crs_apply_code) = (SELECT                    ");
        query.append("                                                        dd.ehrd_crs_code                      ");
        query.append("                                                        ,dd.ehrd_sq_year                      ");
        query.append("                                                        ,dd.ehrd_sq_no                        ");
        query.append("                                                        ,dd.ehrd_crs_apply_code               ");
        query.append("                                                  FROM  TAEDUUSERPLAN dd                      ");
        query.append("                                                  WHERE 1=1                                   ");
        query.append("                                                  AND   dd.comp_no = y.comp_no                ");
        query.append("                                                  AND   dd.eduuserplan_id = y.eduuserplan_id  ");
        query.append("                                                 )                                            ");
        query.append("      )                         AS eduFirstResultScore                                        ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              SFACODE_TO_DESC(d.graduate_state_code,'GRADUATE_STATE_CODE','SYS', '"+user.getCompNo()+"','"+user.getLangId()+"')	");
        query.append("        FROM  EHRD_VW_AI_EDU_USER d                                                           ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   (d.crs_code, d.sq_year, d.sq_no, d.crs_apply_code) = (SELECT                    ");
        query.append("                                                        dd.ehrd_crs_code                      ");
        query.append("                                                        ,dd.ehrd_sq_year                      ");
        query.append("                                                        ,dd.ehrd_sq_no                        ");
        query.append("                                                        ,dd.ehrd_crs_apply_code               ");
        query.append("                                                  FROM  TAEDUUSERPLAN dd                      ");
        query.append("                                                  WHERE 1=1                                   ");
        query.append("                                                  AND   dd.comp_no = y.comp_no                ");
        query.append("                                                  AND   dd.eduuserplan_id = y.eduuserplan_id  ");
        query.append("                                                 )                                            ");
        query.append("      )                         AS eduFirstStatusDesc                                         ");
        query.append("      ,''                       AS eduFirstChargeDesc                                         ");
        query.append("      ,y.description            AS eduSpecialDesc                                             ");
        query.append("      ,y.edu_start_date         AS eduSpecialStartDate                                        ");
        query.append("      ,y.edu_end_date           AS eduSpecialEndDate                                          ");
        query.append("      ,x.description            AS eduPracticalDesc                                           ");
        query.append("      ,SFACODE_TO_DESC(x.note_exam_status,'EXAM_STATUS','SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') AS noteExamStatusDesc   ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              b.emp_name                                                                      ");
        query.append("        FROM  TAEMP b                                                                         ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   b.comp_no = x.comp_no                                                           ");
        query.append("        AND   b.emp_id = x.note_exam_by_id                                                    ");
        query.append("      )                         AS noteExamByName                                             ");
        query.append("      ,SFACODE_TO_DESC(x.work_exam_status,'EXAM_STATUS','SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') AS workExamStatusDesc   ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              b.emp_name                                                                      ");
        query.append("        FROM  TAEMP b                                                                         ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   b.comp_no = x.comp_no                                                           ");
        query.append("        AND   b.emp_id = x.work_exam_by_id                                                    ");
        query.append("      )                         AS workExamByName                                             ");        
        query.append("      ,x.practical_start_date   AS eduPracticalStartDate                                      ");
        query.append("      ,x.practical_end_date     AS eduPracticalEndDate                                        ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              b.emp_name                                                                      ");
        query.append("        FROM  TAEMP b                                                                         ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   b.comp_no = x.comp_no                                                           ");
        query.append("        AND   b.emp_id = (SELECT                                                              ");
        query.append("                                d.emp_id                                                      ");
        query.append("                          FROM  TAEDUPROF d                                                   ");
        query.append("                          WHERE 1=1                                                           ");
        query.append("                          AND   d.comp_no = x.comp_no                                         ");
        query.append("                          AND   d.eduprof_id = x.eduprof_id                                   ");
        query.append("                         )                                                                    ");
        query.append("      )                         AS eduProfName                                                ");
        query.append("      ,SFACODE_TO_DESC(x.is_cert_issue,'IS_USE','SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') AS eduPracticalCertIssueDesc    ");
        query.append("      ,(SELECT                                                                                ");
        query.append("              b.emp_name                                                                      ");
        query.append("        FROM  TAEMP b                                                                         ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   b.comp_no = x.comp_no                                                           ");
        query.append("        AND   b.emp_id = x.rater_id                                                           ");
        query.append("      )                         AS raterName                                                  ");
        query.append("      ,x.comp_date              AS eduPracticalCompDate                                       ");
        query.append("      ,x.is_reexam              AS isReExam                                                   ");
        query.append("      ,x.REMARK                 AS REMARK                                                     ");
        
        query.append("      ,(SELECT                                                                                ");
        query.append("              b.emp_name                                                                      ");
        query.append("        FROM  TAEMP b                                                                         ");
        query.append("        WHERE 1=1                                                                             ");
        query.append("        AND   b.comp_no = x.comp_no                                                           ");
        query.append("        AND   b.emp_id = x.first_exam_by_id                                                   ");
        query.append("      )                         AS firstExamByName                                            ");        
        query.append("      ,x.first_exam_by_id       AS firstExamById                                              ");
        query.append("      ,SFACODE_TO_DESC(x.first_exam_result,'EXAM_STATUS','SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') AS firstExamResultDesc   ");
        query.append("      ,x.first_exam_result      AS firstExamResult                                            ");
        query.append("      ,x.first_exam_score       AS firstExamScore                                             ");
        
        query.append("      ,x.emp_id                 AS empId                                                      ");
        query.append("      ,x.note_exam_by_id        AS noteExamById                                               ");
        query.append("      ,x.work_exam_by_id        AS workExamById                                               ");
        query.append("      ,x.rater_id               AS raterId                                                    ");
        query.append("      ,x.is_cert_issue          AS eduPracticalCertIssue                                      ");
        query.append("      ,x.note_exam_status       AS noteExamStatus                                             ");
        query.append("      ,x.work_exam_status       AS workExamStatus                                             ");
        query.append("      ,y.eduuserplan_id         AS eduUserPlanId                                              ");
        query.append("      ,y.eduuserplansp_id       AS eduUserPlanSpId                                            ");
        query.append("      ,x.eduprof_id             AS eduProfId                                                  ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId                                               ");
        query.append("      ,x.edupractical_id        AS eduPracticalId                                             ");
        query.append("FROM  TAEDUPRACTICAL x                                                                        ");
        query.append("      ,TAEDUSPECIAL y                                                                         ");
        query.append("WHERE 1=1                                                                                     ");
        query.append("AND   x.comp_no = y.comp_no                                                                   ");
        query.append("AND   x.eduspecial_id = y.eduspecial_id                                                       ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.edupractical_id", eduTrevalJobCommonDTO.getEduPracticalId());
        
        EduTrevalJobDetailDTO eduTrevalJobDetailDTO = 
        		(EduTrevalJobDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrevalJobDetailDTO()));
        
        return eduTrevalJobDetailDTO;
    }
    
    public int insertDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUPRACTICAL (  ");
        query.append("    comp_no                   ");
        query.append("    ,edupractical_id          ");
        query.append("    ,eduspecial_id            ");
        query.append("    ,emp_id                   ");
        query.append("    ,eduprof_id               ");
        query.append("    ,description              ");
        query.append("    ,practical_start_date     ");
        query.append("    ,practical_end_date       ");
        query.append("    ,is_cert_issue            ");
        query.append("    ,REMARK                   ");
        query.append("    ,rater_id                 ");
        query.append("    ,note_exam_status         ");
        query.append("    ,note_exam_by_id          ");
        query.append("    ,work_exam_status         ");
        query.append("    ,work_exam_by_id          ");
        query.append("    ,is_reexam                ");
        query.append("    ,first_exam_by_id         ");
        query.append("    ,first_exam_score         ");
        query.append("    ,first_exam_result        ");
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
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append(")                             ");

        objects = new Object[] {
                compNo
                ,eduTrevalJobDetailDTO.getEduPracticalId()
                ,eduTrevalJobDetailDTO.getEduSpecialId()
                ,eduTrevalJobDetailDTO.getEmpId()
                ,eduTrevalJobDetailDTO.getEduProfId()
                ,eduTrevalJobDetailDTO.getEduPracticalDesc()
                ,eduTrevalJobDetailDTO.getEduPracticalStartDate()
                ,eduTrevalJobDetailDTO.getEduPracticalEndDate()
                ,eduTrevalJobDetailDTO.getEduPracticalCertIssue()
                ,eduTrevalJobDetailDTO.getRemark()
                ,eduTrevalJobDetailDTO.getRaterId()
                ,eduTrevalJobDetailDTO.getNoteExamStatus()
                ,eduTrevalJobDetailDTO.getNoteExamById()
                ,eduTrevalJobDetailDTO.getWorkExamStatus()
                ,eduTrevalJobDetailDTO.getWorkExamById()
                ,"N"
                ,eduTrevalJobDetailDTO.getFirstExamById()
                ,eduTrevalJobDetailDTO.getFirstExamScore()
                ,eduTrevalJobDetailDTO.getFirstExamResult()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                                ");
        query.append("      TAEDUPRACTICAL                  ");
        query.append("SET                                   ");
        query.append("      eduprof_id            = ?       ");
        query.append("      ,description          = ?       ");
        query.append("      ,practical_start_date = ?       ");
        query.append("      ,practical_end_date   = ?       ");
        query.append("      ,is_cert_issue        = ?       ");
        query.append("      ,REMARK               = ?       ");
        query.append("      ,rater_id             = ?       ");
        query.append("      ,note_exam_status     = ?       ");
        query.append("      ,note_exam_by_id      = ?       ");
        query.append("      ,work_exam_status     = ?       ");
        query.append("      ,work_exam_by_id      = ?       ");
        query.append("      ,first_exam_by_id     = ?       ");
        query.append("      ,first_exam_score     = ?       ");
        query.append("      ,first_exam_result    = ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   edupractical_id       = ?       ");

        Object[] objects = new Object[] {
                eduTrevalJobDetailDTO.getEduProfId()
                ,eduTrevalJobDetailDTO.getEduPracticalDesc()
                ,eduTrevalJobDetailDTO.getEduPracticalStartDate()
                ,eduTrevalJobDetailDTO.getEduPracticalEndDate()
                ,eduTrevalJobDetailDTO.getEduPracticalCertIssue()
                ,eduTrevalJobDetailDTO.getRemark()
                ,eduTrevalJobDetailDTO.getRaterId()
                ,eduTrevalJobDetailDTO.getNoteExamStatus()
                ,eduTrevalJobDetailDTO.getNoteExamById()
                ,eduTrevalJobDetailDTO.getWorkExamStatus()
                ,eduTrevalJobDetailDTO.getWorkExamById()
                ,eduTrevalJobDetailDTO.getFirstExamById()
                ,eduTrevalJobDetailDTO.getFirstExamScore()
                ,eduTrevalJobDetailDTO.getFirstExamResult()
                ,compNo
                ,eduTrevalJobDetailDTO.getEduPracticalId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    public int reExamDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                                ");
        query.append("      TAEDUPRACTICAL                  ");
        query.append("SET                                   ");
        query.append("      eduprof_id            = ?       ");
        query.append("      ,description          = ?       ");
        query.append("      ,practical_start_date = ?       ");
        query.append("      ,practical_end_date   = ?       ");
        query.append("      ,is_cert_issue        = ?       ");
        query.append("      ,REMARK               = ?       ");
        query.append("      ,rater_id             = ?       ");
        query.append("      ,note_exam_status     = ?       ");
        query.append("      ,note_exam_by_id      = ?       ");
        query.append("      ,work_exam_status     = ?       ");
        query.append("      ,work_exam_by_id      = ?       ");
        query.append("      ,is_reexam            = ?       ");
        query.append("      ,total_score          = ''      ");
        query.append("      ,practical_score      = ''      ");
        query.append("      ,first_exam_by_id     = ?       ");
        query.append("      ,first_exam_score     = ?       ");
        query.append("      ,first_exam_result    = ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   edupractical_id       = ?       ");
        
        Object[] objects = new Object[] {
                eduTrevalJobDetailDTO.getEduProfId()
                ,eduTrevalJobDetailDTO.getEduPracticalDesc()
                ,eduTrevalJobDetailDTO.getEduPracticalStartDate()
                ,eduTrevalJobDetailDTO.getEduPracticalEndDate()
                ,eduTrevalJobDetailDTO.getEduPracticalCertIssue()
                ,eduTrevalJobDetailDTO.getRemark()
                ,eduTrevalJobDetailDTO.getRaterId()
                ,eduTrevalJobDetailDTO.getNoteExamStatus()
                ,eduTrevalJobDetailDTO.getNoteExamById()
                ,eduTrevalJobDetailDTO.getWorkExamStatus()
                ,eduTrevalJobDetailDTO.getWorkExamById()
                ,eduTrevalJobDetailDTO.getIsReExam()
                ,eduTrevalJobDetailDTO.getFirstExamById()
                ,eduTrevalJobDetailDTO.getFirstExamScore()
                ,eduTrevalJobDetailDTO.getFirstExamResult()
                ,compNo
                ,eduTrevalJobDetailDTO.getEduPracticalId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int certConfirmDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                                ");
        query.append("      TAEDUPRACTICAL                  ");
        query.append("SET                                   ");
        query.append("      eduprof_id            = ?       ");
        query.append("      ,description          = ?       ");
        query.append("      ,practical_start_date = ?       ");
        query.append("      ,practical_end_date   = ?       ");
        query.append("      ,is_cert_issue        = ?       ");
        query.append("      ,REMARK               = ?       ");
        query.append("      ,rater_id             = ?       ");
        query.append("      ,note_exam_status     = ?       ");
        query.append("      ,note_exam_by_id      = ?       ");
        query.append("      ,work_exam_status     = ?       ");
        query.append("      ,work_exam_by_id      = ?       ");
        query.append("      ,comp_date            = TO_CHAR(SYSDATE, 'YYYYMMDD')    ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   edupractical_id       = ?       ");
        
        Object[] objects = new Object[] {
                eduTrevalJobDetailDTO.getEduProfId()
                ,eduTrevalJobDetailDTO.getEduPracticalDesc()
                ,eduTrevalJobDetailDTO.getEduPracticalStartDate()
                ,eduTrevalJobDetailDTO.getEduPracticalEndDate()
                ,eduTrevalJobDetailDTO.getEduPracticalCertIssue()
                ,eduTrevalJobDetailDTO.getRemark()
                ,eduTrevalJobDetailDTO.getRaterId()
                ,eduTrevalJobDetailDTO.getNoteExamStatus()
                ,eduTrevalJobDetailDTO.getNoteExamById()
                ,eduTrevalJobDetailDTO.getWorkExamStatus()
                ,eduTrevalJobDetailDTO.getWorkExamById()
                ,compNo
                ,eduTrevalJobDetailDTO.getEduPracticalId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateEduUserPlan(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                        ");
        query.append("      TAEDUUSERPLAN           ");
        query.append("SET                           ");
        query.append("      edu_status = 'C'        ");
        query.append("      ,result_start_date  = ? ");
        query.append("      ,result_end_date    = ? ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no             = ? ");
        query.append("AND   eduuserplan_id      = ? ");

        Object[] objects = new Object[] {
                eduTrevalJobDetailDTO.getEduPracticalStartDate()
                ,eduTrevalJobDetailDTO.getEduPracticalEndDate()
                ,compNo
                ,eduTrevalJobDetailDTO.getEduUserPlanSpId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertUserCert(String eduUsrCertId, EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("INSERT INTO TAEDUUSRCERT (                                                    ");
        query.append("    comp_no                                                                   ");
        query.append("    ,eduusrcert_id                                                            ");
        query.append("    ,educert_id                                                               ");
        query.append("    ,emp_id                                                                   ");
        query.append("    ,educrslst_id                                                             ");
        query.append("    ,eduusrcert_status                                                        ");
        query.append("    ,eduusrcert_type                                                          ");
        query.append("    ,issue_auth                                                               ");
        query.append("    ,issue_date                                                               ");
        query.append("    ,exp_date                                                                 ");
        query.append("    ,educertserial_id                                                         ");
        query.append(")                                                                             ");
        query.append("SELECT                                                                        ");
        query.append("      '" + compNo + "'                                  AS comp_no            ");
        query.append("      ,'" + eduUsrCertId + "'                           AS eduusrcert_id      ");
        query.append("      ,y.educert_id                                     AS educert_id         ");
        query.append("      ,x.emp_id                                         AS emp_id             ");
        query.append("      ,y.educrslst_id                                   AS educrslst_id       ");
        query.append("      ,'W'                                              AS eduusrcert_status  ");
        query.append("      ,'A'                                              AS eduusrcert_type    ");
        query.append("      ,(SELECT                                                                ");
        query.append("              a.issue_auth                                                    ");
        query.append("        FROM  TAEDUCERT a                                                     ");
        query.append("        WHERE 1=1                                                             ");
        query.append("        AND   a.comp_no = y.comp_no                                           ");
        query.append("        AND   a.educert_id = y.educert_id                                     ");
        query.append("      )                     AS issue_auth                                     ");
        query.append("      ,TO_CHAR(SYSDATE, 'YYYYMMDD')                     AS issue_date         ");
        query.append("      ,TO_CHAR(ADD_MONTHS(SYSDATE-1, 60), 'YYYYMMDD')   AS exp_date           ");
        
        query.append("      ,CASE WHEN NVL((SELECT              ");
        query.append("                            COUNT(1)              ");
        query.append("                      FROM  TAEDUCERT a               ");
        query.append("                            ,TAEDUUSRCERT b               ");
        query.append("                      WHERE 1=1               ");
        query.append("                      AND   a.comp_no = b.comp_no             ");
        query.append("                      AND   a.educert_id = b.educert_id               ");
        query.append("                      AND   b.educert_id = y.educert_id       ");
        query.append("                      AND   b.emp_id = x.emp_id               ");
        query.append("                    ), 0) > 0             ");
        query.append("            THEN (SELECT              ");
        query.append("                        NVL(TO_CHAR(MAX(b.educertserial_id)), TO_CHAR(TO_NUMBER(MAX((SELECT       ");
        query.append("                                                                                 MAX(educertserial_id)        ");
        query.append("                                                                           FROM  TAEDUUSRCERT     ");
        query.append("                                                                           WHERE 1=1      ");
        query.append("                                                                           AND   educert_id = y.educert_id        ");
        query.append("                           )))+1))                            ");
        query.append("                  FROM  TAEDUUSRCERT b                ");
        query.append("                  WHERE 1=1       ");
        query.append("                  AND   b.educert_id = y.educert_id               ");
        query.append("                  AND   b.comp_no = y.comp_no             ");
        query.append("                  AND   b.emp_id = x.emp_id               ");
        query.append("                 )                ");
        query.append("            ELSE (SELECT              ");
        query.append("                        NVL(TO_CHAR(TO_NUMBER(MAX(b.educertserial_id)) + 1), 1)               ");
        query.append("                  FROM  TAEDUUSRCERT b                ");
        query.append("                  WHERE 1=1               ");
        query.append("                  AND   b.comp_no = y.comp_no             ");
//        query.append("                  AND   b.educert_id = y.educert_id       ");
        query.append("                  AND   b.educert_id IN (SELECT               ");
        query.append("                                               aa.educert_id              ");
        query.append("                                         FROM  TAEDUCERT aa               ");
        query.append("                                         WHERE 1=1                ");
        query.append("                                         AND   aa.cert_eq_num = (SELECT               ");
        query.append("                                                                       bb.cert_eq_num             ");
        query.append("                                                                 FROM  TAEDUCERT bb               ");
        query.append("                                                                 WHERE 1=1                ");
        query.append("                                                                 AND   bb.comp_no = y.comp_no             ");
        query.append("                                                                 AND   bb.educert_id = y.educert_id               ");
        query.append("                                                                )             ");
        query.append("                                         )                ");
        query.append("                 )                ");
        query.append("      END                                               AS educertserial_id                   ");

        query.append("FROM  TAEDUPRACTICAL x                                                        ");
        query.append("      ,TAEDUSPECIAL y                                                         ");
        query.append("WHERE 1=1                                                                     ");
        query.append("AND   x.comp_no = y.comp_no                                                   ");
        query.append("AND   x.eduspecial_id = y.eduspecial_id                                       ");
        query.append("AND   x.comp_no = '" + compNo + "'                                            ");
        query.append("AND   x.edupractical_id = '" + eduTrevalJobDetailDTO.getEduPracticalId() + "' ");
        
        return getJdbcTemplate().update(query.toString());
    }

    public int insertUserCertHist(String eduUsrCertId, EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("INSERT INTO TAEDUUSRCERTHIST (                                                ");
        query.append("    comp_no                                                                   ");
        query.append("    ,eduusrcerthist_id                                                        ");
        query.append("    ,eduusrcert_id                                                            ");
        query.append("    ,eduusrcert_status                                                        ");
        query.append("    ,eduusrcert_type                                                          ");
        query.append("    ,emp_id                                                                   ");
        query.append("    ,issue_date                                                               ");
        query.append("    ,exp_date                                                                 ");
        query.append(")                                                                             ");
        query.append("SELECT                                                                        ");
        query.append("      '" + compNo + "'                                  AS comp_no            ");
        query.append("      ,SQAEDUUSRCERTHIST_ID.NEXTVAL                     AS eduusrcerthist_id  ");
        query.append("      ,'" + eduUsrCertId + "'                           AS eduusrcert_id      ");
        query.append("      ,'W'                                              AS eduusrcert_status  ");
        query.append("      ,'A'                                              AS eduusrcert_type    ");
        query.append("      ,x.emp_id                                         AS emp_id             ");
        query.append("      ,TO_CHAR(SYSDATE, 'YYYYMMDD')                     AS issue_date         ");
        query.append("      ,TO_CHAR(ADD_MONTHS(SYSDATE-1, 60), 'YYYYMMDD')   AS exp_date           ");
        query.append("FROM  TAEDUPRACTICAL x                                                        ");
        query.append("WHERE 1=1                                                                     ");
        query.append("AND   x.comp_no = '" + compNo + "'                                            ");
        query.append("AND   x.edupractical_id = '" + eduTrevalJobDetailDTO.getEduPracticalId() + "' ");
        
        return getJdbcTemplate().update(query.toString());
    }
}
