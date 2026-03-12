package enhance.kac.edu.yearplan.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.yearplan.dao.EduYearPlanTargetSpListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetSpListDTO;

/**
 * 교과목관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduYearPlanTargetSpListDAOTarget"
 * @spring.txbn id="eduYearPlanTargetSpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduYearPlanTargetSpListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduYearPlanTargetSpListDAO
{
    public List findList(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO, User user) throws IOException
    { 
        QueryBuffer query = new QueryBuffer(); 

//        query.append("SELECT                                                                ");
//        query.append("      ''                        AS isDelCheck                         ");
//        query.append("      ,''                       AS seqNo                              ");
//        query.append("      ,(SELECT                                                        ");
//        query.append("              a.description                                           ");
//        query.append("        FROM  TADEPT a                                                ");
//        query.append("        WHERE 1=1                                                     ");
//        query.append("        AND   a.comp_no = x.comp_no                                   ");
//        query.append("        AND   a.dept_id = (SELECT                                     ");
//        query.append("                                 b.dept_id                            ");
//        query.append("                           FROM  TAEMP b                              ");
//        query.append("                           WHERE 1=1                                  ");
//        query.append("                           AND   b.comp_no = x.comp_no                ");
//        query.append("                           AND   b.emp_id = x.emp_id                  ");
//        query.append("                          )                                           ");
//        query.append("      )                         AS deptDesc                           ");
//        query.append("      ,y.description            AS eduCrslstDesc                      ");
//        query.append("      ,(SELECT                                                        ");
//        query.append("              CASE WHEN b.position IS NOT NULL                        ");
//        query.append("                   THEN b.position || ' ' || b.emp_name               ");
//        query.append("                   ELSE b.emp_name                                    ");
//        query.append("              END                                                     ");
//        query.append("        FROM  TAEMP b                                                 ");
//        query.append("        WHERE 1=1                                                     ");
//        query.append("        AND   b.comp_no = x.comp_no                                   ");
//        query.append("        AND   b.emp_id = x.emp_id                                     ");
//        query.append("      )                         AS eduEmpName                         ");
//        query.append("      ,x.edu_start_date         AS eduStartDate                       ");
//        query.append("      ,x.edu_end_date           AS eduEndDate                         ");
//        query.append("      ,NVL((SELECT                                                    ");
//        query.append("                  SUM(c.edu_total_time)                               ");
//        query.append("            FROM  TAEDUSPECIALLIST c                                  ");
//        query.append("            WHERE 1=1                                                 ");
//        query.append("            AND   c.comp_no = x.comp_no                               ");
//        query.append("            AND   c.eduspecial_id = x.eduspecial_id                   ");
//        query.append("          ), 0)                 AS eduTotalTime                       ");
//        query.append("      ,SFAEDUSPECIAL_TCH(x.eduspecial_id, x.comp_no)    AS eduTchList ");
//        query.append("      ,x.remark                 AS remark                             ");
//        query.append("      ,x.eduspecial_id          AS eduSpecialId                       ");
//        query.append("FROM  TAEDUSPECIAL x                                                  ");
//        query.append("      ,TAEDUCRSLST y                                                  ");
//        query.append("WHERE 1=1                                                             ");
//        query.append("AND   x.comp_no = y.comp_no                                           ");
//        query.append("AND   x.educrslst_id = y.educrslst_id                                 ");
        
        query.append("SELECT        ");
        query.append("      x.isDelCheck        ");
        query.append("      ,x.seqNo        ");
        query.append("      ,x.deptDesc     ");
        query.append("      ,x.eduCrslstDesc        ");
        query.append("      ,x.eduEmpName       ");
        query.append("      ,x.eduStartDate     ");
        query.append("      ,x.eduEndDate       ");
        query.append("      ,x.eduTotalTime     ");
        query.append("      ,x.REMARK       ");
        query.append("      ,x.eduSpecialId     ");
        query.append("FROM  ( SELECT                                                                        ");
        query.append("              ''                        AS isDelCheck                                 ");
        query.append("              ,''                       AS seqNo                                      ");
        query.append("              ,(SELECT                                                                ");
        query.append("                      a.description                                                   ");
        query.append("                FROM  TADEPT a                                                        ");
        query.append("                WHERE 1=1                                                             ");
        query.append("                AND   a.comp_no = x.comp_no                                           ");
        query.append("                AND   a.dept_id = (SELECT                                             ");
        query.append("                                         b.dept_id                                    ");
        query.append("                                   FROM  TAEMP b                                      ");
        query.append("                                   WHERE 1=1                                          ");
        query.append("                                   AND   b.comp_no = x.comp_no                        ");
        query.append("                                   AND   b.emp_id = x.emp_id                          ");
        query.append("                                  )                                                   ");
        query.append("              )                         AS deptDesc                                   ");
        query.append("              ,y.description            AS eduCrslstDesc                              ");
        query.append("              ,(SELECT                                                                ");
        query.append("                      CASE WHEN b.position IS NOT NULL                                ");
        query.append("                           THEN b.position || ' ' || b.emp_name                       ");
        query.append("                           ELSE b.emp_name                                            ");
        query.append("                      END                                                             ");
        query.append("                FROM  TAEMP b                                                         ");
        query.append("                WHERE 1=1                                                             ");
        query.append("                AND   b.comp_no = x.comp_no                                           ");
        query.append("                AND   b.emp_id = x.emp_id                                             ");
        query.append("              )                         AS eduEmpName                                 ");
        query.append("              ,x.edu_start_date         AS eduStartDate                               ");
        query.append("              ,x.edu_end_date           AS eduEndDate                                 ");
        query.append("              ,NVL((SELECT                                                            ");
        query.append("                          SUM(c.edu_total_time)                                       ");
        query.append("                    FROM  TAEDUSPECIALLIST c                                          ");
        query.append("                    WHERE 1=1                                                         ");
        query.append("                    AND   c.comp_no = x.comp_no                                       ");
        query.append("                    AND   c.eduspecial_id = x.eduspecial_id                           ");
        query.append("                  ), 0)                 AS eduTotalTime                               ");
        query.append("              ,SFAEDUSPECIAL_TCH(x.eduspecial_id, x.comp_no)    AS eduTchList         ");
        query.append("              ,x.REMARK                 AS REMARK                                     ");
        query.append("              ,x.eduspecial_id          AS eduSpecialId       ");
        query.append("              ,x.emp_id                 AS emp_id                             ");
        query.append("              ,x.comp_no                AS comp_no        ");
        query.append("        FROM  TAEDUSPECIAL x                                                          ");
        query.append("              ,TAEDUCRSLST y                                                          ");
        query.append("        WHERE 1=1                                                                     ");
        query.append("        AND   x.comp_no = y.comp_no                                                   ");
        query.append("        AND   x.educrslst_id = y.educrslst_id                                         ");
        query.append("        UNION ALL     ");
        query.append("        SELECT        ");
        query.append("              ''                        AS isDelCheck                                 ");
        query.append("              ,''                       AS seqNo                                      ");
        query.append("              ,(SELECT                                                                ");
        query.append("                      a.description                                                   ");
        query.append("                FROM  TADEPT a                                                        ");
        query.append("                WHERE 1=1                                                             ");
        query.append("                AND   a.comp_no = x.comp_no                                           ");
        query.append("                AND   a.dept_id = (SELECT                                             ");
        query.append("                                         b.dept_id                                    ");
        query.append("                                   FROM  TAEMP b                                      ");
        query.append("                                   WHERE 1=1                                          ");
        query.append("                                   AND   b.comp_no = x.comp_no                        ");
        query.append("                                   AND   b.emp_id = x.emp_id                          ");
        query.append("                                  )                                                   ");
        query.append("              )                         AS deptDesc                                   ");
        query.append("              ,y.description            AS eduCrslstDesc                              ");
        query.append("              ,(SELECT                                                                ");
        query.append("                      CASE WHEN b.position IS NOT NULL                                ");
        query.append("                           THEN b.position || ' ' || b.emp_name                       ");
        query.append("                           ELSE b.emp_name                                            ");
        query.append("                      END                                                             ");
        query.append("                FROM  TAEMP b                                                         ");
        query.append("                WHERE 1=1                                                             ");
        query.append("                AND   b.comp_no = x.comp_no                                           ");
        query.append("                AND   b.emp_id = x.emp_id                                             ");
        query.append("              )                         AS eduEmpName                                 ");
        query.append("              ,x.result_start_date      AS eduStartDate                               ");
        query.append("              ,x.result_end_date        AS eduEndDate                                 ");
        query.append("              ,0                        AS eduTotalTime                               ");
        query.append("              ,''                       AS eduTchList         ");
        query.append("              ,y.REMARK                 AS REMARK                                     ");
        query.append("              ,x.eduuserplan_id         AS eduSpecialId                               ");
        query.append("              ,x.emp_id                 AS emp_id     ");
        query.append("              ,x.comp_no                AS comp_no        ");
        query.append("        FROM  TAEDUUSERPLAN x     ");
        query.append("              ,TAEDUCRSLST y      ");
        query.append("        WHERE 1=1     ");
        query.append("        AND   x.comp_no = y.comp_no       ");
        query.append("        AND   x.educrslst_id = y.educrslst_id                                         ");
        query.append("        AND   y.educert_id IS NULL        ");
        query.append("        AND   y.educrslst_type = 'M'      ");
        query.append("      ) x        ");
        query.append("WHERE 1=1");
        
        //현재일자를 기준으로 2년전 1월 1일을 기준으로 그 뒤 데이터 조회
        //날짜를 조건으로 안 줄 경우 전체조회가 계속되므로 조건을 줌
        query.append("AND   x.eduStartDate >= SUBSTR(TO_CHAR(ADD_MONTHS(SYSDATE, -24), 'YYYYMMDD'), 0, 4) || '0101'   ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduYearPlanCommonDTO, eduYearPlanTargetSpListDTO, user));
        query.append("ORDER BY (SELECT                                          ");
        query.append("                a.description                             ");
        query.append("          FROM  TADEPT a                                  ");
        query.append("          WHERE 1=1                                       ");
        query.append("          AND   a.comp_no = x.comp_no                     ");
        query.append("          AND   a.dept_id = (SELECT                       ");
        query.append("                                   b.dept_id              ");
        query.append("                             FROM  TAEMP b                ");
        query.append("                             WHERE 1=1                    ");
        query.append("                             AND   b.comp_no = x.comp_no  ");
        query.append("                             AND   b.emp_id = x.emp_id    ");
        query.append("                            )                             ");
        query.append("         )                                                ");

        return getJdbcTemplate().queryForList(query.toString(eduYearPlanCommonDTO.getIsLoadMaxCount(),eduYearPlanCommonDTO.getFirstRow()));
    } 
    
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO, User user) throws IOException
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                            ");
        query.append("      COUNT(1)                    ");
        query.append("FROM  ( SELECT                                                                        ");
        query.append("              ''                        AS isDelCheck                                 ");
        query.append("              ,''                       AS seqNo                                      ");
        query.append("              ,(SELECT                                                                ");
        query.append("                      a.description                                                   ");
        query.append("                FROM  TADEPT a                                                        ");
        query.append("                WHERE 1=1                                                             ");
        query.append("                AND   a.comp_no = x.comp_no                                           ");
        query.append("                AND   a.dept_id = (SELECT                                             ");
        query.append("                                         b.dept_id                                    ");
        query.append("                                   FROM  TAEMP b                                      ");
        query.append("                                   WHERE 1=1                                          ");
        query.append("                                   AND   b.comp_no = x.comp_no                        ");
        query.append("                                   AND   b.emp_id = x.emp_id                          ");
        query.append("                                  )                                                   ");
        query.append("              )                         AS deptDesc                                   ");
        query.append("              ,y.description            AS eduCrslstDesc                              ");
        query.append("              ,(SELECT                                                                ");
        query.append("                      CASE WHEN b.position IS NOT NULL                                ");
        query.append("                           THEN b.position || ' ' || b.emp_name                       ");
        query.append("                           ELSE b.emp_name                                            ");
        query.append("                      END                                                             ");
        query.append("                FROM  TAEMP b                                                         ");
        query.append("                WHERE 1=1                                                             ");
        query.append("                AND   b.comp_no = x.comp_no                                           ");
        query.append("                AND   b.emp_id = x.emp_id                                             ");
        query.append("              )                         AS eduEmpName                                 ");
        query.append("              ,x.edu_start_date         AS eduStartDate                               ");
        query.append("              ,x.edu_end_date           AS eduEndDate                                 ");
        query.append("              ,NVL((SELECT                                                            ");
        query.append("                          SUM(c.edu_total_time)                                       ");
        query.append("                    FROM  TAEDUSPECIALLIST c                                          ");
        query.append("                    WHERE 1=1                                                         ");
        query.append("                    AND   c.comp_no = x.comp_no                                       ");
        query.append("                    AND   c.eduspecial_id = x.eduspecial_id                           ");
        query.append("                  ), 0)                 AS eduTotalTime                               ");
        query.append("              ,SFAEDUSPECIAL_TCH(x.eduspecial_id, x.comp_no)    AS eduTchList         ");
        query.append("              ,x.REMARK                 AS REMARK                                     ");
        query.append("              ,x.eduspecial_id          AS eduSpecialId       ");
        query.append("              ,x.emp_id                 AS emp_id                             ");
        query.append("              ,x.comp_no                AS comp_no        ");
        query.append("        FROM  TAEDUSPECIAL x                                                          ");
        query.append("              ,TAEDUCRSLST y                                                          ");
        query.append("        WHERE 1=1                                                                     ");
        query.append("        AND   x.comp_no = y.comp_no                                                   ");
        query.append("        AND   x.educrslst_id = y.educrslst_id                                         ");
        query.append("        UNION ALL     ");
        query.append("        SELECT        ");
        query.append("              ''                        AS isDelCheck                                 ");
        query.append("              ,''                       AS seqNo                                      ");
        query.append("              ,(SELECT                                                                ");
        query.append("                      a.description                                                   ");
        query.append("                FROM  TADEPT a                                                        ");
        query.append("                WHERE 1=1                                                             ");
        query.append("                AND   a.comp_no = x.comp_no                                           ");
        query.append("                AND   a.dept_id = (SELECT                                             ");
        query.append("                                         b.dept_id                                    ");
        query.append("                                   FROM  TAEMP b                                      ");
        query.append("                                   WHERE 1=1                                          ");
        query.append("                                   AND   b.comp_no = x.comp_no                        ");
        query.append("                                   AND   b.emp_id = x.emp_id                          ");
        query.append("                                  )                                                   ");
        query.append("              )                         AS deptDesc                                   ");
        query.append("              ,y.description            AS eduCrslstDesc                              ");
        query.append("              ,(SELECT                                                                ");
        query.append("                      CASE WHEN b.position IS NOT NULL                                ");
        query.append("                           THEN b.position || ' ' || b.emp_name                       ");
        query.append("                           ELSE b.emp_name                                            ");
        query.append("                      END                                                             ");
        query.append("                FROM  TAEMP b                                                         ");
        query.append("                WHERE 1=1                                                             ");
        query.append("                AND   b.comp_no = x.comp_no                                           ");
        query.append("                AND   b.emp_id = x.emp_id                                             ");
        query.append("              )                         AS eduEmpName                                 ");
        query.append("              ,x.result_start_date      AS eduStartDate                               ");
        query.append("              ,x.result_end_date        AS eduEndDate                                 ");
        query.append("              ,0                        AS eduTotalTime                               ");
        query.append("              ,''                       AS eduTchList         ");
        query.append("              ,y.REMARK                 AS REMARK                                     ");
        query.append("              ,x.eduuserplan_id         AS eduSpecialId                               ");
        query.append("              ,x.emp_id                 AS emp_id     ");
        query.append("              ,x.comp_no                AS comp_no        ");
        query.append("        FROM  TAEDUUSERPLAN x     ");
        query.append("              ,TAEDUCRSLST y      ");
        query.append("        WHERE 1=1     ");
        query.append("        AND   x.comp_no = y.comp_no       ");
        query.append("        AND   x.educrslst_id = y.educrslst_id                                         ");
        query.append("        AND   y.educert_id IS NULL        ");
        query.append("        AND   y.educrslst_type = 'M'      ");
        query.append("      ) x        ");
        query.append("WHERE 1=1");
        
        //현재일자를 기준으로 2년전 1월 1일을 기준으로 그 뒤 데이터 조회
        //날짜를 조건으로 안 줄 경우 전체조회가 계속되므로 조건을 줌
        query.append("AND   x.eduStartDate >= SUBSTR(TO_CHAR(ADD_MONTHS(SYSDATE, -24), 'YYYYMMDD'), 0, 4) || '0101'   ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduYearPlanCommonDTO, eduYearPlanTargetSpListDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        
        
        return query.toString();
    }
}
