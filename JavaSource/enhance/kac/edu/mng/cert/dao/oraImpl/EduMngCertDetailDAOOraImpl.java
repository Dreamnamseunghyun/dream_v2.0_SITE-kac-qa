package enhance.kac.edu.mng.cert.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.DateUtil;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO;

/**
 * 자격증관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="eduMngCertDetailDAOTarget"
 * @spring.txbn id="eduMngCertDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngCertDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngCertDetailDAO
{
    public EduMngCertDetailDTO findDetail(EduMngCertCommonDTO eduMngCertCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                                    ");
        query.append("      (SELECT                                                             ");
        query.append("             a.description                                                ");
        query.append("       FROM  TADEPT a                                                     ");
        query.append("       WHERE 1=1                                                          ");
        query.append("       AND   a.comp_no = x.comp_no                                        ");
        query.append("       AND   a.dept_id = (SELECT                                          ");
        query.append("                                aa.dept_id                                ");
        query.append("                          FROM  TAEMP aa                                  ");
        query.append("                          WHERE 1=1                                       ");
        query.append("                          AND   aa.comp_no = x.comp_no                    ");
        query.append("                          AND   aa.emp_id = x.emp_id                      ");
        query.append("                         )                                                ");
        query.append("      )                         AS deptDesc                               ");
        query.append("      ,(SELECT                                                            ");
        query.append("              aa.emp_name                                                 ");
        query.append("        FROM  TAEMP aa                                                    ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   aa.comp_no = x.comp_no                                      ");
        query.append("        AND   aa.emp_id = x.emp_id                                        ");
        query.append("      )                         AS empName                                ");
        query.append("      ,y.educert_no             AS eduCertNo                              ");
        query.append("      ,y.description            AS eduCertDesc                            ");
        query.append("      ,y.cert_eq_desc           AS certEqDesc                             ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLangId()+"') AS eduUsrCertTypeDesc         ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLangId()+"')   AS eduUsrCertStatusDesc ");
        query.append("      ,x.issue_auth             AS issueAuth                              ");
        query.append("      ,x.issue_date             AS issueDate                              ");
        query.append("      ,x.exp_date               AS expDate                                ");
//        query.append("      ,y.cert_eq_num || '-' || x.educertserial_id AS eduCertSerialId      ");
        query.append("      ,y.cert_eq_num  		  AS certEqNum 							    ");
        query.append("      ,x.educertserial_id 	  AS eduCertSerialId      					");
        query.append("      ,x.emp_id                 AS empId                                  ");
        query.append("      ,x.educert_id             AS eduCertId                              ");
        query.append("      ,x.eduusrcert_type        AS eduUsrCertType                         ");
        query.append("      ,x.eduusrcert_status      AS eduUsrCertStatus                       ");
        query.append("      ,x.eduusrcert_id          AS eduUsrCertId                           ");
        query.append("      ,x.DEPT_DESC              AS eduDeptDesc   							");
        query.append("    , (SELECT MAX(p.result_end_date)										");
        query.append("        FROM TAEDUCRSMAP      z											");
        query.append("                        ,TAEDUUSERPLAN   p								");
        query.append("        WHERE 1=1															");
        query.append("        AND z.comp_no           =  x.comp_no     							");
        query.append("        AND  z.educrslst_id      = x.educrslst_id							");
        query.append("        AND z.comp_no           =  p.comp_no								");
        query.append("    AND  p.emp_id             =  x.emp_id									");
        query.append("    AND z.p_educrslst_id  =  p.educrslst_id)        AS eduEndDate 		");
        query.append("		,x.rank_desc              AS rankDesc                               ");
        query.append("		,x.ups_desc               AS upsDesc                                ");
        query.append("		,x.noti_law               AS notiLaw                                ");
        query.append("      ,x.exp_date_backup        AS expDateBackup                          ");
        query.append("      ,x.remark                                                           ");
        query.append("FROM  TAEDUUSRCERT x                                                      ");
        query.append("      ,TAEDUCERT y                                                        ");
        query.append("WHERE 1=1                                                                 ");
        query.append("AND   x.comp_no = y.comp_no                                               ");
        query.append("AND   x.educert_id = y.educert_id                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduusrcert_id", eduMngCertCommonDTO.getEduUsrCertId());
        
        EduMngCertDetailDTO eduMngCertDetailDTO = 
                (EduMngCertDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngCertDetailDTO()));
        
        return eduMngCertDetailDTO;
    }
    
    public int insertDetail(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUUSRCERT (            ");
        query.append("    comp_no                           ");
        query.append("    ,eduusrcert_id                    ");
        query.append("    ,educert_id                       ");
        query.append("    ,emp_id                           ");
        query.append("    ,educrslst_id                     ");
        query.append("    ,eduusrcert_status                ");
        query.append("    ,eduusrcert_type                  ");
        query.append("    ,issue_auth                       ");
        query.append("    ,issue_date                       ");
        query.append("    ,exp_date                         ");
        query.append("    ,dept_desc                        ");
        query.append("    ,REMARK                           ");
        query.append("    ,rank_desc                        ");
        query.append("    ,ups_desc                         ");
        query.append("    ,noti_law                         ");
        query.append("    ,educertserial_id                 ");
        query.append(")                                     ");
        query.append("SELECT                            ");
        query.append("     ?                  AS comp_no                        ");
        query.append("     ,?                 AS eduusrcert_id                  ");
        query.append("     ,?                 AS educert_id                     ");
        query.append("     ,?                 AS emp_id                         ");
        query.append("     ,?                 AS educrslst_id                   ");
        query.append("     ,?                 AS eduusrcert_status              ");
        query.append("     ,?                 AS eduusrcert_type                ");
        query.append("     ,?                 AS issue_auth                     ");
        query.append("     ,?                 AS issue_date                     ");
        query.append("     ,?                 AS exp_date                       ");
        query.append("     ,?                 AS dept_desc                      ");
        query.append("     ,?                 AS REMARK                         ");
        query.append("     ,?                 AS rank_desc                      ");
        query.append("     ,?                 AS ups_desc                       ");
        query.append("     ,?                 AS noti_law                       ");
        query.append("     ,CASE WHEN NVL((SELECT                           ");
        query.append("                            COUNT(1)                              ");
        query.append("                      FROM  TAEDUCERT a                               ");
        query.append("                            ,TAEDUUSRCERT b                               ");
        query.append("                      WHERE 1=1                               ");
        query.append("                      AND   a.comp_no = b.comp_no                             ");
        query.append("                      AND   a.educert_id = b.educert_id                               ");
        query.append("                      AND   b.educert_id = ?                  ");
        query.append("                      AND   b.emp_id = ?                          ");
        query.append("                      AND   b.comp_no = ?                             ");
        query.append("                    ), 0) > 0                             ");
        query.append("           THEN (SELECT                           ");
        query.append("                        TO_CHAR(MAX(b.educertserial_id))                          ");
        query.append("                  FROM  TAEDUUSRCERT b                                ");
        query.append("                  WHERE 1=1                       ");
        query.append("                  AND   b.educert_id = ?                          ");
        query.append("                  AND   b.emp_id = ?                          ");
        query.append("                  AND   b.comp_no = ?                         ");
        query.append("                 )                                ");
        query.append("            ELSE (SELECT                              ");
        query.append("                        NVL(TO_CHAR(TO_NUMBER(MAX(b.educertserial_id)) + 1), 1)                               ");
        query.append("                  FROM  TAEDUUSRCERT b                                ");
        query.append("                  WHERE 1=1                               ");
        query.append("                  AND   b.comp_no = ?                         ");
//        query.append("                  AND   b.educert_id = ?                         ");
        query.append("                  AND   b.educert_id IN (SELECT                               ");
        query.append("                                               aa.educert_id                              ");
        query.append("                                         FROM  TAEDUCERT aa                               ");
        query.append("                                         WHERE 1=1                                ");
        query.append("                                         AND   aa.cert_eq_num = (SELECT                               ");
        query.append("                                                                       bb.cert_eq_num                             ");
        query.append("                                                                 FROM  TAEDUCERT bb                               ");
        query.append("                                                                 WHERE 1=1                                ");
        query.append("                                                                 AND   bb.comp_no = ?                         ");
        query.append("                                                                 AND   bb.educert_id = ?                          ");
        query.append("                                                                )                             ");
        query.append("                                         )                                ");
        query.append("                 )                                ");
        query.append("     END as educertserial_id          ");
        query.append("FROM dual                                     ");

        objects = new Object[] {
                compNo
                ,eduMngCertDetailDTO.getEduUsrCertId()
                ,eduMngCertDetailDTO.getEduCertId()
                ,eduMngCertDetailDTO.getEmpId()
                ,eduMngCertDetailDTO.getEduCrslstId()
                ,eduMngCertDetailDTO.getEduUsrCertStatus()
                ,eduMngCertDetailDTO.getEduUsrCertType()
                ,eduMngCertDetailDTO.getIssueAuth()
                ,eduMngCertDetailDTO.getIssueDate()
                ,eduMngCertDetailDTO.getExpDate()
                ,eduMngCertDetailDTO.getEduDeptDesc()
                ,eduMngCertDetailDTO.getRemark()
                ,eduMngCertDetailDTO.getRankDesc()
                ,eduMngCertDetailDTO.getUpsDesc()
                ,eduMngCertDetailDTO.getNotiLaw()
                ,eduMngCertDetailDTO.getEduCertId()
                ,eduMngCertDetailDTO.getEmpId()
                ,user.getCompNo()
                ,eduMngCertDetailDTO.getEduCertId()
                ,eduMngCertDetailDTO.getEmpId()
                ,user.getCompNo()
                ,user.getCompNo()
                ,user.getCompNo()
                ,eduMngCertDetailDTO.getEduCertId()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateSerialId(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE                        ");
        query.append("      TAEDUUSRCERT            ");
        query.append("SET                           ");
        query.append("      educertserial_id    =  ");
        query.append("                              CASE WHEN NVL((SELECT                     ");
        query.append("                                                    COUNT(1)                      ");
        query.append("                                              FROM  TAEDUCERT a                       ");
        query.append("                                                    ,TAEDUUSRCERT b                       ");
        query.append("                                              WHERE 1=1                       ");
        query.append("                                              AND   a.comp_no = b.comp_no                     ");
        query.append("                                              AND   a.educert_id = b.educert_id                       ");
        query.append("                                              AND   b.educert_id = ?             ");
        query.append("                                              AND   b.emp_id = ?                     ");
        query.append("                                              AND   b.comp_no = ?                     ");
        query.append("                                            ), 0) > 0                     ");
        query.append("                                    THEN (SELECT                      ");
        query.append("                                                TO_CHAR(MAX(b.educertserial_id))                  ");
        query.append("                                          FROM  TAEDUUSRCERT b                        ");
        query.append("                                          WHERE 1=1               ");
        query.append("                                          AND   b.educert_id = ?                     ");
        query.append("                                          AND   b.emp_id = ?                     ");
        query.append("                                          AND   b.comp_no = ?                   ");
        query.append("                                         )                        ");
        query.append("                                    ELSE (SELECT                      ");
        query.append("                                                TO_CHAR(TO_NUMBER(MAX(b.educertserial_id)) + 1)                       ");
        query.append("                                          FROM  TAEDUUSRCERT b                        ");
        query.append("                                          WHERE 1=1                       ");
        query.append("                                          AND   b.comp_no = ?                   ");
        query.append("                                          AND   b.educert_id IN (SELECT                       ");
        query.append("                                                                       aa.educert_id                      ");
        query.append("                                                                 FROM  TAEDUCERT aa                       ");
        query.append("                                                                 WHERE 1=1                        ");
        query.append("                                                                 AND   aa.cert_eq_num = (SELECT                       ");
        query.append("                                                                                               bb.cert_eq_num                     ");
        query.append("                                                                                         FROM  TAEDUCERT bb                       ");
        query.append("                                                                                         WHERE 1=1                        ");
        query.append("                                                                                         AND   bb.comp_no = ?                   ");
        query.append("                                                                                         AND   bb.educert_id = ?                     ");
        query.append("                                                                                        )                     ");
        query.append("                                                                 )                        ");
        query.append("                                         )                        ");
        query.append("                              END     ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no             = ? ");
        query.append("AND   eduusrcert_id       = ? ");
        
        Object[] objects = new Object[] {
                eduMngCertDetailDTO.getEduCertId()
                ,eduMngCertDetailDTO.getEmpId()
                ,user.getCompNo()
                ,eduMngCertDetailDTO.getEduCertId()
                ,eduMngCertDetailDTO.getEmpId()
                ,user.getCompNo()
                ,user.getCompNo()
                ,user.getCompNo()
                ,eduMngCertDetailDTO.getEduCertId()
                ,user.getCompNo()
                ,eduMngCertCommonDTO.getEduUsrCertId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    
    public int updateDetail(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE                        ");
        query.append("      TAEDUUSRCERT            ");
        query.append("SET                           ");
        query.append("      remark              = ? ");
        query.append("      ,issue_date         = ? ");
        query.append("      ,exp_date           = ? ");
        query.append("      ,dept_desc          = ? ");
        query.append("      ,educertserial_id   = ? ");
        query.append("      ,rank_desc          = ? ");
        query.append("      ,ups_desc           = ? ");
        query.append("      ,noti_law           = ? ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no             = ? ");
        query.append("AND   eduusrcert_id       = ? ");
        
        Object[] objects = new Object[] {
                eduMngCertDetailDTO.getRemark()
                ,eduMngCertDetailDTO.getIssueDate()
                ,eduMngCertDetailDTO.getExpDate()
                ,eduMngCertDetailDTO.getEduDeptDesc()
                ,eduMngCertDetailDTO.getEduCertSerialId()
                ,eduMngCertDetailDTO.getRankDesc()
                ,eduMngCertDetailDTO.getUpsDesc()
                ,eduMngCertDetailDTO.getNotiLaw()
                ,user.getCompNo()
                ,eduMngCertCommonDTO.getEduUsrCertId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateIssue(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE                        ");
        query.append("      TAEDUUSRCERT            ");
        query.append("SET                           ");
        query.append("      eduusrcert_status   = ? ");
        query.append("      ,eduusrcert_type    = ? ");
        query.append("      ,issue_date         = ? ");
        query.append("      ,exp_date           = ? ");
        query.append("      ,remark             = ? ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no             = ? ");
        query.append("AND   eduusrcert_id       = ? ");
    
        Object[] objects = new Object[] {
                eduMngCertDetailDTO.getEduUsrCertStatus()
                ,eduMngCertDetailDTO.getEduUsrCertType()
                ,eduMngCertDetailDTO.getIssueDate()
                ,eduMngCertDetailDTO.getExpDate()
                ,eduMngCertDetailDTO.getRemark()
                ,user.getCompNo()
                ,eduMngCertCommonDTO.getEduUsrCertId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateStop(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO,User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE                        ");
        query.append("      TAEDUUSRCERT            ");
        query.append("SET                           ");
        query.append("      eduusrcert_status   = ? ");
        query.append("      ,remark             = ? ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no             = ? ");
        query.append("AND   eduusrcert_id       = ? ");
    
        Object[] objects = new Object[] {
                eduMngCertDetailDTO.getEduUsrCertStatus()
                ,eduMngCertDetailDTO.getRemark()
                ,user.getCompNo()
                ,eduMngCertCommonDTO.getEduUsrCertId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateCancel(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO,User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE                        ");
        query.append("      TAEDUUSRCERT            ");
        query.append("SET                           ");
        query.append("      eduusrcert_status   = ? ");
        query.append("      ,exp_date           = ? ");
        query.append("      ,exp_date_backup    = ? ");
        query.append("      ,remark             = ? ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no             = ? ");
        query.append("AND   eduusrcert_id       = ? ");
    
        Object[] objects = new Object[] {
                eduMngCertDetailDTO.getEduUsrCertStatus()
                ,eduMngCertDetailDTO.getExpDate()
                ,eduMngCertDetailDTO.getExpDateBackup()
                ,eduMngCertDetailDTO.getRemark()
                ,user.getCompNo()
                ,eduMngCertCommonDTO.getEduUsrCertId()
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }
    public int updateExpiry(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO,User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE                        ");
        query.append("      TAEDUUSRCERT            ");
        query.append("SET                           ");
        query.append("      eduusrcert_status   = ? ");
        query.append("      ,exp_date           = ? ");
        query.append("      ,remark             = ? ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no             = ? ");
        query.append("AND   eduusrcert_id       = ? ");
    
        Object[] objects = new Object[] {
                eduMngCertDetailDTO.getEduUsrCertStatus()
                ,eduMngCertDetailDTO.getExpDate()
                ,eduMngCertDetailDTO.getRemark()
                ,user.getCompNo()
                ,eduMngCertCommonDTO.getEduUsrCertId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int eduUsrcertHistInput(EduMngCertCommonDTO eduMngCertCommonDTO,EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        String stopDate = "";
        if("S".equals(eduMngCertDetailDTO.getEduUsrCertStatus()))
        {
            stopDate = DateUtil.getDate();
        }

        query.append("INSERT INTO TAEDUUSRCERTHIST (    ");
        query.append("    comp_no                       ");
        query.append("    ,eduusrcerthist_id            ");
        query.append("    ,eduusrcert_id                ");
        query.append("    ,eduusrcert_status            ");
        query.append("    ,eduusrcert_type              ");
        query.append("    ,emp_id                       ");
        query.append("    ,issue_date                   ");
        query.append("    ,exp_date                     ");
        query.append("    ,remark                       ");
        query.append("    ,stop_date                    ");
        query.append(") VALUES (                        ");
        query.append("    ?                             ");
        query.append("    ,SQAEDUUSRCERTHIST_ID.NEXTVAL ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append(")                                 ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                ,eduMngCertCommonDTO.getEduUsrCertId()
                ,eduMngCertDetailDTO.getEduUsrCertStatus()
                ,eduMngCertDetailDTO.getEduUsrCertType()
                ,eduMngCertDetailDTO.getEmpId()
                ,eduMngCertDetailDTO.getIssueDate()
                ,eduMngCertDetailDTO.getExpDate()
                ,eduMngCertDetailDTO.getRemark()
                ,stopDate
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
