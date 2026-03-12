package enhance.kac.edu.mng.course.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.course.dao.EduMngCourseListDAO;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;

/**
 * 교과목관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduMngCourseListDAOTarget"
 * @spring.txbn id="eduMngCourseListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngCourseListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngCourseListDAO
{
    public List findList(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user) throws IOException
    { 
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT                                                    ");
        query.append("      ''                        AS isDelCheck             ");
        query.append("      ,''                       AS seqNo                  ");
        query.append("      ,x.description            AS courseListDesc         ");
        query.append("      ,x.course_time            AS courseTime             ");
        query.append("      ,x.is_use                 AS isUse                  ");
        query.append("      ,x.ord_no                 AS ordNo                  ");
        query.append("      ,(SELECT                                            ");
        query.append("              a.educert_no                                ");
        query.append("        FROM  TAEDUCERT a                                 ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.comp_no = x.comp_no                       ");
        query.append("        AND   a.educert_id = x.educert_id                 ");
        query.append("      )                         AS eduCertNo              ");
        query.append("      ,(SELECT                                            ");
        query.append("              a.cert_eq_desc                              ");
        query.append("        FROM  TAEDUCERT a                                 ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.comp_no = x.comp_no                       ");
        query.append("        AND   a.educert_id = x.educert_id                 ");
        query.append("      )                         AS certEqDesc             ");
        query.append("      ,(SELECT                                            ");
        query.append("              a.description                               ");
        query.append("        FROM  TAEDUCERT a                                 ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.comp_no = x.comp_no                       ");
        query.append("        AND   a.educert_id = x.educert_id                 ");
        query.append("      )                         AS eduCertDesc            ");
        query.append("      ,x.remark                 AS remark                 ");
        query.append("      ,x.course_comment         AS courseComment          ");
        query.append("      ,x.educert_id             AS eduCertId              ");
        query.append("      ,x.courselist_id          AS courseListId           ");
        query.append("FROM  TAEDUCOURSELIST x                                   ");
        query.append("WHERE 1=1                                                 ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduMngCourseCommonDTO, user));
        query.append("ORDER BY x.educert_id, x.ord_no                           ");

        return getJdbcTemplate().queryForList(query.toString(eduMngCourseCommonDTO.getIsLoadMaxCount(),eduMngCourseCommonDTO.getFirstRow()));
    } 
    
    public String findTotalCount(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user) throws IOException
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                            ");
        query.append("      count(1)                    ");
        query.append("FROM  TAEDUCOURSELIST x           ");
        query.append("WHERE 1=1                         ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduMngCourseCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if (!"".equals(eduMngCourseCommonDTO.getCourseListId()))
        {
            query.getAndQuery("x.courselist_id", eduMngCourseCommonDTO.getCourseListId());
            return query.toString();
        }
        query.getLikeQuery("x.description", eduMngCourseCommonDTO.getFilterCourseListDesc());
        query.getAndQuery("x.educert_id", eduMngCourseCommonDTO.getFilterEduCertId());
        
        if(eduMngCourseCommonDTO.getFilterEduCertDesc() != null && !"".equals(eduMngCourseCommonDTO.getFilterEduCertDesc()))
        {
            query.append("AND   x.educert_id IN (SELECT             ");
            query.append("                             a.educert_id ");
            query.append("                       FROM  TAEDUCERT a  ");
            query.append("                       WHERE 1=1          ");
            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.getLikeQuery("a.description", eduMngCourseCommonDTO.getFilterEduCertDesc());
            query.append("                      )                   ");
        }
        
        return query.toString();
    }
}
