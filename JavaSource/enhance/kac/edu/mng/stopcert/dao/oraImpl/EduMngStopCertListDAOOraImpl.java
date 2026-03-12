package enhance.kac.edu.mng.stopcert.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.stopcert.dao.EduMngStopCertListDAO;
import enhance.kac.edu.mng.stopcert.dto.EduMngStopCertCommonDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduMngStopCertListDAOTarget"
 * @spring.txbn id="eduMngStopCertListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngStopCertListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngStopCertListDAO
{
    public List findList(EduMngStopCertCommonDTO eduMngStopCertCommonDTO, User user) throws IOException
    { 
        QueryBuffer query = new QueryBuffer(); 

        String checkMonth = "1";
        if(eduMngStopCertCommonDTO.getFilterMonthCheck() != null && !"".equals(eduMngStopCertCommonDTO.getFilterMonthCheck()))
        {
            switch (eduMngStopCertCommonDTO.getFilterMonthCheck())
            {
                case "11" :
                    checkMonth = "1";
                    break;
                case "10" :
                    checkMonth = "2";
                    break;
                case "9" :
                    checkMonth = "3";
                    break;
                case "8" :
                    checkMonth = "4";
                    break;
                case "7" :
                    checkMonth = "5";
                    break;
                case "6" :
                    checkMonth = "6";
                    break;
                default :
                    checkMonth = "1";
            }
        }
        query.append("SELECT * FROM (       ");
        query.append("SELECT                                                                            ");
        query.append("      ''                        AS isDelCheck                                     ");
        query.append("      ,''                       AS seqNo                                          ");
        query.append("      ,(SELECT                                                                    ");
        query.append("              a.description                                                       ");
        query.append("        FROM  TADEPT a                                                            ");
        query.append("        WHERE 1=1                                                                 ");
        query.append("        AND   a.comp_no = x.comp_no                                               ");
        query.append("        AND   a.dept_id = (SELECT                                                 ");
        query.append("                                 aa.dept_id                                       ");
        query.append("                           FROM  TAEMP aa                                         ");
        query.append("                           WHERE 1=1                                              ");
        query.append("                           AND   aa.comp_no = x.comp_no                           ");
        query.append("                           AND   aa.emp_id = x.emp_id                             ");
        query.append("                          )                                                       ");
        query.append("      )                         AS deptDesc                                       ");
        query.append("      ,(SELECT                                                                    ");
        query.append("              aa.emp_name                                                         ");
        query.append("        FROM  TAEMP aa                                                            ");
        query.append("        WHERE 1=1                                                                 ");
        query.append("        AND   aa.comp_no = x.comp_no                                              ");
        query.append("        AND   aa.emp_id = x.emp_id                                                ");
        query.append("      )                         AS empName                                        ");
        query.append("      ,y.description            AS eduCertDesc                                    ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLang()+"') AS eduUsrCertTypeDesc               ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLang()+"')   AS eduUsrCertStatusDesc       ");
        query.append("      ,x.issue_auth             AS issueAuth                                      ");
        query.append("      ,x.issue_date             AS issueDate                                      ");
        query.append("      ,x.exp_date               AS expDate                                        ");
        query.append("      ,SFACODE_TO_DESC('DATE','CERT_STOP_TARGET','SYS','','"+user.getLang()+"')   AS stopTypeDesc       ");
        query.append("      ,'DATE'                   AS stopType       ");
        query.append("      ,x.emp_id                 AS empId                                          ");
        query.append("      ,x.educert_id             AS eduCertId                                      ");
        query.append("      ,x.eduusrcert_type        AS eduUsrCertType                                 ");
        query.append("      ,x.eduusrcert_status      AS eduUsrCertStatus                               ");
        query.append("      ,x.eduusrcert_id          AS eduUsrCertId                                   ");
        query.append("FROM  TAEDUUSRCERT x                                                              ");
        query.append("      ,TAEDUCERT y                                                                ");
        query.append("WHERE 1=1                                                                         ");
        query.append("AND   x.comp_no = y.comp_no                                                       ");
        query.append("AND   x.educert_id = y.educert_id                                                 ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append("AND   x.eduusrcert_status IN ('I', 'E')       ");
        query.append("AND   x.exp_date <= TO_CHAR(ADD_MONTHS(SYSDATE, "+checkMonth+"), 'YYYYMMDD')      ");
        query.append(this.getWhere(eduMngStopCertCommonDTO, user));
        query.append("UNION ALL         ");
        query.append("SELECT                                                                            ");
        query.append("      ''                        AS isDelCheck                                     ");
        query.append("      ,''                       AS seqNo                                          ");
        query.append("      ,(SELECT                                                                    ");
        query.append("              a.description                                                       ");
        query.append("        FROM  TADEPT a                                                            ");
        query.append("        WHERE 1=1                                                                 ");
        query.append("        AND   a.comp_no = x.comp_no                                               ");
        query.append("        AND   a.dept_id = (SELECT                                                 ");
        query.append("                                 aa.dept_id                                       ");
        query.append("                           FROM  TAEMP aa                                         ");
        query.append("                           WHERE 1=1                                              ");
        query.append("                           AND   aa.comp_no = x.comp_no                           ");
        query.append("                           AND   aa.emp_id = x.emp_id                             ");
        query.append("                          )                                                       ");
        query.append("      )                         AS deptDesc                                       ");
        query.append("      ,(SELECT                                                                    ");
        query.append("              aa.emp_name                                                         ");
        query.append("        FROM  TAEMP aa                                                            ");
        query.append("        WHERE 1=1                                                                 ");
        query.append("        AND   aa.comp_no = x.comp_no                                              ");
        query.append("        AND   aa.emp_id = x.emp_id                                                ");
        query.append("      )                         AS empName                                        ");
        query.append("      ,y.description            AS eduCertDesc                                    ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLang()+"') AS eduUsrCertTypeDesc               ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLang()+"')   AS eduUsrCertStatusDesc       ");
        query.append("      ,x.issue_auth             AS issueAuth                                      ");
        query.append("      ,x.issue_date             AS issueDate                                      ");
        query.append("      ,x.exp_date               AS expDate                                        ");
        query.append("      ,SFACODE_TO_DESC('TIME','CERT_STOP_TARGET','SYS','','"+user.getLang()+"')   AS stopTypeDesc       ");
        query.append("      ,'TIME'                   AS stopType       ");
        query.append("      ,x.emp_id                 AS empId                                          ");
        query.append("      ,x.educert_id             AS eduCertId                                      ");
        query.append("      ,x.eduusrcert_type        AS eduUsrCertType                                 ");
        query.append("      ,x.eduusrcert_status      AS eduUsrCertStatus                               ");
        query.append("      ,x.eduusrcert_id          AS eduUsrCertId                                   ");
        query.append("FROM  TAEDUUSRCERT x                                                              ");
        query.append("      ,TAEDUCERT y                                                                ");
        query.append("WHERE 1=1                                                                         ");
        query.append("AND   x.comp_no = y.comp_no                                                       ");
        query.append("AND   x.educert_id = y.educert_id                                                 ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append("AND   x.eduusrcert_status IN ('I', 'E')       ");
        query.append("AND   x.issue_date <= TO_CHAR(ADD_MONTHS(SYSDATE, -12), 'YYYYMMDD')       ");
        query.append(this.getWhere(eduMngStopCertCommonDTO, user));
        query.append("AND   (x.educert_id, x.emp_id) IN (SELECT             ");
        query.append("                                        b.educert_id              ");
        query.append("                                        ,a.emp_id             ");
        query.append("                                  FROM  (SELECT               ");
        query.append("                                               bb.emp_id              ");
        query.append("                                               ,aa.eqctg_id               ");
        query.append("                                         FROM  (SELECT                ");
        query.append("                                                      a.eqctg_id              ");
        query.append("                                                      ,a.p_eqctg_id               ");
        query.append("                                                      ,(SELECT                ");
        query.append("                                                              p_eqctg_id              ");
        query.append("                                                        FROM  TAEQCTG b               ");
        query.append("                                                        WHERE 1=1             ");
        query.append("                                                        AND   b.comp_no = a.comp_no               ");
        query.append("                                                        AND   b.eqctg_id = a.p_eqctg_id               ");
        query.append("                                                        AND   b.eqctg_type = 'AS' ");
        query.append("                                                      ) AS p_p_eqctg_id               ");
        query.append("                                                FROM  TAEQCTG a               ");
        query.append("                                                WHERE 1=1             ");
        query.append("                                                AND   is_lowest_lvl = 'Y'             ");
        query.append("                                                AND   eqctg_type = 'AS' ");
        query.append("                                               ) aa               ");
        query.append("                                               ,(SELECT                       ");
        query.append("                                                       c.emp_id                   ");
        query.append("                                                       ,c.eqctg_id                    ");
        query.append("                                                 FROM  (SELECT                    ");
        query.append("                                                              b.emp_id                    ");
        query.append("                                                              ,b.eqctg_id                     ");
        query.append("                                                        FROM  (SELECT                     ");
        query.append("                                                                     emp_id                       ");
        query.append("                                                                     ,worktable_id                ");
        query.append("                                                                     ,SUM(work_time) AS total_work_time                       ");
        query.append("                                                               FROM  TADAILYWORKTABLE                     ");
        query.append("                                                               WHERE 1=1                      ");
        query.append("                                                               AND   comp_no='"+user.getCompNo()+"'                ");
        query.append("                                                               AND   work_date <= TO_CHAR(SYSDATE-1, 'YYYYMMDD')                      ");
        query.append("                                                               AND   work_date >= TO_CHAR(ADD_MONTHS(SYSDATE, -"+eduMngStopCertCommonDTO.getFilterMonthCheck()+"), 'YYYYMMDD')                       ");
        query.append("                                                               GROUP BY emp_id, worktable_id                              ");
        query.append("                                                              ) a             ");
        query.append("                                                              ,TAEDUWORKEQCTG b                   ");
        query.append("                                                        WHERE 1=1             ");
        query.append("                                                        AND   a.emp_id = b.emp_id             ");
        query.append("                                                        AND   a.worktable_id = b.worktable_id                     ");
        query.append("                                                        AND   a.total_work_time < 100                     ");
        query.append("                                                        GROUP BY b.emp_id, b.eqctg_id                     ");
        query.append("                                                       ) c                ");
        query.append("                                                ) bb                      ");
        query.append("                                                 WHERE 1=1                        ");
        query.append("                                                 AND   aa.p_p_eqctg_id = bb.eqctg_id                      ");
        query.append("                                                 GROUP BY bb.emp_id, aa.eqctg_id                      ");
        query.append("                                        ) a                       ");
        query.append("                                        ,(SELECT              ");
        query.append("                                                x.eqctg_id                ");
        query.append("                                                ,MAX(y.educert_id) AS educert_id              ");
        query.append("                                                ,MAX(y.educrslst_id) AS educrslst_id              ");
        query.append("                                          FROM  TAEDUCRSEQ x              ");
        query.append("                                                ,TAEDUCRSLST y                ");
        query.append("                                          WHERE 1=1               ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append("                                          AND   x.comp_no = y.comp_no             ");
        query.append("                                          AND   x.educrslst_id = y.educrslst_id               ");
        query.append("                                          AND   y.educrslst_type = 'M'                ");
        query.append("                                          AND   y.is_use = 'Y'                ");
        query.append("                                          GROUP BY x.eqctg_id             ");
        query.append("                                        ) b               ");
        query.append("                                  WHERE 1=1               ");
        query.append("                                  AND   a.eqctg_id = b.eqctg_id               ");
        query.append("                                 )                ");
        query.append(") x               ");
        query.append("WHERE 1=1                     ");
        query.getOrderByQuery("x.eduUsrCertId", eduMngStopCertCommonDTO.getOrderBy(), eduMngStopCertCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduMngStopCertCommonDTO.getIsLoadMaxCount(),eduMngStopCertCommonDTO.getFirstRow()));
    } 
    
    public String findTotalCount(EduMngStopCertCommonDTO eduMngStopCertCommonDTO, User user) throws IOException
    {
        QueryBuffer query = new QueryBuffer();
        
        String checkMonth = "1";
        if(eduMngStopCertCommonDTO.getFilterMonthCheck() != null && !"".equals(eduMngStopCertCommonDTO.getFilterMonthCheck()))
        {
            switch (eduMngStopCertCommonDTO.getFilterMonthCheck())
            {
                case "11" :
                    checkMonth = "1";
                    break;
                case "10" :
                    checkMonth = "2";
                    break;
                case "9" :
                    checkMonth = "3";
                    break;
                case "8" :
                    checkMonth = "4";
                    break;
                case "7" :
                    checkMonth = "5";
                    break;
                case "6" :
                    checkMonth = "6";
                    break;
                default :
                    checkMonth = "1";
            }
        }
        query.append("SELECT count(*) FROM (       ");
        query.append("SELECT                                                                            ");
        query.append("      ''                        AS isDelCheck                                     ");
        query.append("      ,''                       AS seqNo                                          ");
        query.append("      ,(SELECT                                                                    ");
        query.append("              a.description                                                       ");
        query.append("        FROM  TADEPT a                                                            ");
        query.append("        WHERE 1=1                                                                 ");
        query.append("        AND   a.comp_no = x.comp_no                                               ");
        query.append("        AND   a.dept_id = (SELECT                                                 ");
        query.append("                                 aa.dept_id                                       ");
        query.append("                           FROM  TAEMP aa                                         ");
        query.append("                           WHERE 1=1                                              ");
        query.append("                           AND   aa.comp_no = x.comp_no                           ");
        query.append("                           AND   aa.emp_id = x.emp_id                             ");
        query.append("                          )                                                       ");
        query.append("      )                         AS deptDesc                                       ");
        query.append("      ,(SELECT                                                                    ");
        query.append("              aa.emp_name                                                         ");
        query.append("        FROM  TAEMP aa                                                            ");
        query.append("        WHERE 1=1                                                                 ");
        query.append("        AND   aa.comp_no = x.comp_no                                              ");
        query.append("        AND   aa.emp_id = x.emp_id                                                ");
        query.append("      )                         AS empName                                        ");
        query.append("      ,y.description            AS eduCertDesc                                    ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLang()+"') AS eduUsrCertTypeDesc               ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLang()+"')   AS eduUsrCertStatusDesc       ");
        query.append("      ,x.issue_auth             AS issueAuth                                      ");
        query.append("      ,x.issue_date             AS issueDate                                      ");
        query.append("      ,x.exp_date               AS expDate                                        ");
        query.append("      ,x.emp_id                 AS empId                                          ");
        query.append("      ,x.educert_id             AS eduCertId                                      ");
        query.append("      ,x.eduusrcert_type        AS eduUsrCertType                                 ");
        query.append("      ,x.eduusrcert_status      AS eduUsrCertStatus                               ");
        query.append("      ,x.eduusrcert_id          AS eduUsrCertId                                   ");
        query.append("      ,'DATE'                   AS stopType       ");
        query.append("FROM  TAEDUUSRCERT x                                                              ");
        query.append("      ,TAEDUCERT y                                                                ");
        query.append("WHERE 1=1                                                                         ");
        query.append("AND   x.comp_no = y.comp_no                                                       ");
        query.append("AND   x.educert_id = y.educert_id                                                 ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append("AND   x.eduusrcert_status IN ('I', 'E')       ");
        query.append("AND   x.exp_date <= TO_CHAR(ADD_MONTHS(SYSDATE, "+checkMonth+"), 'YYYYMMDD')      ");
        query.append(this.getWhere(eduMngStopCertCommonDTO, user));
        query.append("UNION ALL         ");
        query.append("SELECT                                                                            ");
        query.append("      ''                        AS isDelCheck                                     ");
        query.append("      ,''                       AS seqNo                                          ");
        query.append("      ,(SELECT                                                                    ");
        query.append("              a.description                                                       ");
        query.append("        FROM  TADEPT a                                                            ");
        query.append("        WHERE 1=1                                                                 ");
        query.append("        AND   a.comp_no = x.comp_no                                               ");
        query.append("        AND   a.dept_id = (SELECT                                                 ");
        query.append("                                 aa.dept_id                                       ");
        query.append("                           FROM  TAEMP aa                                         ");
        query.append("                           WHERE 1=1                                              ");
        query.append("                           AND   aa.comp_no = x.comp_no                           ");
        query.append("                           AND   aa.emp_id = x.emp_id                             ");
        query.append("                          )                                                       ");
        query.append("      )                         AS deptDesc                                       ");
        query.append("      ,(SELECT                                                                    ");
        query.append("              aa.emp_name                                                         ");
        query.append("        FROM  TAEMP aa                                                            ");
        query.append("        WHERE 1=1                                                                 ");
        query.append("        AND   aa.comp_no = x.comp_no                                              ");
        query.append("        AND   aa.emp_id = x.emp_id                                                ");
        query.append("      )                         AS empName                                        ");
        query.append("      ,y.description            AS eduCertDesc                                    ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLang()+"') AS eduUsrCertTypeDesc               ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLang()+"')   AS eduUsrCertStatusDesc       ");
        query.append("      ,x.issue_auth             AS issueAuth                                      ");
        query.append("      ,x.issue_date             AS issueDate                                      ");
        query.append("      ,x.exp_date               AS expDate                                        ");
        query.append("      ,x.emp_id                 AS empId                                          ");
        query.append("      ,x.educert_id             AS eduCertId                                      ");
        query.append("      ,x.eduusrcert_type        AS eduUsrCertType                                 ");
        query.append("      ,x.eduusrcert_status      AS eduUsrCertStatus                               ");
        query.append("      ,x.eduusrcert_id          AS eduUsrCertId                                   ");
        query.append("      ,'TIME'                   AS stopType       ");
        query.append("FROM  TAEDUUSRCERT x                                                              ");
        query.append("      ,TAEDUCERT y                                                                ");
        query.append("WHERE 1=1                                                                         ");
        query.append("AND   x.comp_no = y.comp_no                                                       ");
        query.append("AND   x.educert_id = y.educert_id                                                 ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append("AND   x.eduusrcert_status IN ('I', 'E')       ");
        query.append("AND   x.issue_date <= TO_CHAR(ADD_MONTHS(SYSDATE, -12), 'YYYYMMDD')       ");
        query.append(this.getWhere(eduMngStopCertCommonDTO, user));
        query.append("AND   (x.educert_id, x.emp_id) IN (SELECT             ");
        query.append("                                        b.educert_id              ");
        query.append("                                        ,a.emp_id             ");
        query.append("                                  FROM  (SELECT               ");
        query.append("                                               bb.emp_id              ");
        query.append("                                               ,aa.eqctg_id               ");
        query.append("                                         FROM  (SELECT                ");
        query.append("                                                      a.eqctg_id              ");
        query.append("                                                      ,a.p_eqctg_id               ");
        query.append("                                                      ,(SELECT                ");
        query.append("                                                              p_eqctg_id              ");
        query.append("                                                        FROM  TAEQCTG b               ");
        query.append("                                                        WHERE 1=1             ");
        query.append("                                                        AND   b.eqctg_type = 'AS' ");
        query.append("                                                        AND   b.comp_no = a.comp_no               ");
        query.append("                                                        AND   b.eqctg_id = a.p_eqctg_id               ");
        query.append("                                                      ) AS p_p_eqctg_id               ");
        query.append("                                                FROM  TAEQCTG a               ");
        query.append("                                                WHERE 1=1             ");
        query.append("                                                AND   is_lowest_lvl = 'Y'             ");
        query.append("                                                AND   eqctg_type = 'AS' ");
        query.append("                                               ) aa               ");
        query.append("                                               ,(SELECT                       ");
        query.append("                                                       c.emp_id                   ");
        query.append("                                                       ,c.eqctg_id                    ");
        query.append("                                                 FROM  (SELECT                    ");
        query.append("                                                              b.emp_id                    ");
        query.append("                                                              ,b.eqctg_id                     ");
        query.append("                                                        FROM  (SELECT                     ");
        query.append("                                                                     emp_id                       ");
        query.append("                                                                     ,worktable_id                ");
        query.append("                                                                     ,SUM(work_time) AS total_work_time                       ");
        query.append("                                                               FROM  TADAILYWORKTABLE                     ");
        query.append("                                                               WHERE 1=1                      ");
        query.append("                                                               AND   comp_no='"+user.getCompNo()+"'                ");
        query.append("                                                               AND   work_date <= TO_CHAR(SYSDATE-1, 'YYYYMMDD')                      ");
        query.append("                                                               AND   work_date >= TO_CHAR(ADD_MONTHS(SYSDATE, -"+eduMngStopCertCommonDTO.getFilterMonthCheck()+"), 'YYYYMMDD')                       ");
        query.append("                                                               GROUP BY emp_id, worktable_id                              ");
        query.append("                                                              ) a             ");
        query.append("                                                              ,TAEDUWORKEQCTG b                   ");
        query.append("                                                        WHERE 1=1             ");
        query.append("                                                        AND   a.emp_id = b.emp_id             ");
        query.append("                                                        AND   a.worktable_id = b.worktable_id                     ");
        query.append("                                                        AND   a.total_work_time < 100                     ");
        query.append("                                                        GROUP BY b.emp_id, b.eqctg_id                     ");
        query.append("                                                       ) c                ");
        query.append("                                                ) bb                      ");
        query.append("                                                 WHERE 1=1                        ");
        query.append("                                                 AND   aa.p_p_eqctg_id = bb.eqctg_id                      ");
        query.append("                                                 GROUP BY bb.emp_id, aa.eqctg_id                      ");
        query.append("                                        ) a                       ");
        query.append("                                        ,(SELECT              ");
        query.append("                                                x.eqctg_id                ");
        query.append("                                                ,MAX(y.educert_id) AS educert_id              ");
        query.append("                                                ,MAX(y.educrslst_id) AS educrslst_id              ");
        query.append("                                          FROM  TAEDUCRSEQ x              ");
        query.append("                                                ,TAEDUCRSLST y                ");
        query.append("                                          WHERE 1=1               ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append("                                          AND   x.comp_no = y.comp_no             ");
        query.append("                                          AND   x.educrslst_id = y.educrslst_id               ");
        query.append("                                          AND   y.educrslst_type = 'M'                ");
        query.append("                                          AND   y.is_use = 'Y'                ");
        query.append("                                          GROUP BY x.eqctg_id             ");
        query.append("                                        ) b               ");
        query.append("                                  WHERE 1=1               ");
        query.append("                                  AND   a.eqctg_id = b.eqctg_id               ");
        query.append("                                 )                ");
        query.append(") x               ");
        query.append("WHERE 1=1                     ");

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduMngStopCertCommonDTO eduMngStopCertCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if (!"".equals(eduMngStopCertCommonDTO.getEduUsrCertId()))
        {
            query.getAndQuery("x.eduusrcert_id", eduMngStopCertCommonDTO.getEduUsrCertId());
            return query.toString();
        }
        
        //부서
        if(!"".equals(eduMngStopCertCommonDTO.getFilterDeptId()) && eduMngStopCertCommonDTO.getFilterDeptId() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.dept_id = '" + eduMngStopCertCommonDTO.getFilterDeptId() + "'  ");
            query.append("                 )                                                                    ");
        }
        else if(!"".equals(eduMngStopCertCommonDTO.getFilterDeptDesc()) && eduMngStopCertCommonDTO.getFilterDeptDesc() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                        ,TADEPT dd                                                    ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.comp_no = dd.comp_no                                        ");
            query.append("                  AND   d.dept_id = dd.dept_id                                        ");
            query.append("                  AND   UPPER(dd.description) LIKE UPPER('%" + eduMngStopCertCommonDTO.getFilterDeptDesc() + "%')    ");
            query.append("                 )                                                                    ");
            query.append("");
        }
        //성명
        query.getCodeLikeQuery("x.emp_id","(SELECT y.emp_name "
                + "FROM TAEMP y "
                + "WHERE y.comp_no=x.comp_no "
                + "AND y.emp_id=x.emp_id)", eduMngStopCertCommonDTO.getFilterEmpId(), eduMngStopCertCommonDTO.getFilterEmpName());
        //자격증
        query.getAndQuery("x.educert_id", eduMngStopCertCommonDTO.getFilterEduCertId());
        //취득일자
        query.getAndDateQuery("x.issue_date", eduMngStopCertCommonDTO.getFilterIssueStartDate(), eduMngStopCertCommonDTO.getFilterIssueEndDate());
        //유효일자
        query.getAndDateQuery("x.exp_date", eduMngStopCertCommonDTO.getFilterExpStartDate(), eduMngStopCertCommonDTO.getFilterExpEndDate());

        return query.toString();
    }
}
