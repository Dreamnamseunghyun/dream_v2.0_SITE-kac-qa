package enhance.kac.edu.yearplan.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.yearplan.dao.EduYearPlanCourseListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCourseCommonDTO;

/**
 * 교과목관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduYearPlanCourseListDAOTarget"
 * @spring.txbn id="eduYearPlanCourseListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduYearPlanCourseListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduYearPlanCourseListDAO
{
    public List findList(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO, User user) throws IOException
    { 
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT                                                ");
        query.append("      ''                        AS isDelCheck         ");
        query.append("      ,''                       AS seqNo              ");
        query.append("      ,(SELECT                                        ");
        query.append("              MAX(a.description)                      ");
        query.append("        FROM  TAEDUCRSLST a                           ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.educert_id = x.educert_id             ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.is_use = 'Y'                          ");
        query.append("      )                         AS eduCrslstDesc      ");
        query.append("      ,(SELECT                                        ");
        query.append("              MAX(SFACODE_TO_DESC(a.educrslst_type,'EDUCRSLST_TYPE','SYS','" + user.getCompNo() + "','" + user.getLang() + "'))        ");
        query.append("        FROM  TAEDUCRSLST a                           ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.educert_id = x.educert_id             ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.is_use = 'Y'                          ");
        query.append("      )                         AS eduCrsTypeDesc     ");
        query.append("      ,x.description            AS eduCourseDesc      ");
        query.append("      ,x.course_time            AS eduCourseTime      ");
        query.append("      ,x.REMARK                 AS REMARK             ");
        query.append("      ,x.courselist_id          AS eduCourseListId    ");
        query.append("      ,(SELECT                                        ");
        query.append("              MAX(a.EDUCRSLST_ID)                     ");
        query.append("        FROM  TAEDUCRSLST a                           ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.educert_id = x.educert_id             ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.is_use = 'Y'                          ");
        query.append("      )                         AS eduCrslstId        ");
        query.append("FROM  TAEDUCOURSELIST x                               ");
        query.append("WHERE 1=1                                             ");
        query.append("AND   x.is_use = 'Y'                                  ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduYearPlanCommonDTO, eduYearPlanCourseCommonDTO, user));
        query.append("ORDER BY x.educert_id, x.ord_no, x.courselist_id      ");

        return getJdbcTemplate().queryForList(query.toString(eduYearPlanCommonDTO.getIsLoadMaxCount(),eduYearPlanCommonDTO.getFirstRow()));
    } 
    
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO, User user) throws IOException
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                            ");
        query.append("      COUNT(1)                    ");
        query.append("FROM  TAEDUCOURSELIST x           ");
        query.append("WHERE 1=1                         ");
        query.append("AND   x.is_use = 'Y'              ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduYearPlanCommonDTO, eduYearPlanCourseCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        return query.toString();
    }
}
