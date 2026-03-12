package enhance.kac.edu.mng.course.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.course.dao.EduMngCourseDetailDAO;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;
import enhance.kac.edu.mng.course.dto.EduMngCourseDetailDTO;

/**
 * 교과목관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="eduMngCourseDetailDAOTarget"
 * @spring.txbn id="eduMngCourseDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngCourseDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngCourseDetailDAO
{
    public EduMngCourseDetailDTO findDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      x.description             AS courseListDesc ");
        query.append("      ,x.course_time            AS courseTime     ");
        query.append("      ,x.is_use                 AS isUse          ");
        query.append("      ,x.remark                 AS remark         ");
        query.append("      ,x.ord_no                 AS ordNo          ");
        query.append("      ,(SELECT                                    ");
        query.append("              a.educert_no                        ");
        query.append("        FROM  TAEDUCERT a                         ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = x.comp_no               ");
        query.append("        AND   a.educert_id = x.educert_id         ");
        query.append("      )                         AS eduCertNo      ");
        query.append("      ,(SELECT                                    ");
        query.append("              a.cert_eq_desc                      ");
        query.append("        FROM  TAEDUCERT a                         ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = x.comp_no               ");
        query.append("        AND   a.educert_id = x.educert_id         ");
        query.append("      )                         AS certEqDesc     ");
        query.append("      ,(SELECT                                    ");
        query.append("              a.description                       ");
        query.append("        FROM  TAEDUCERT a                         ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = x.comp_no               ");
        query.append("        AND   a.educert_id = x.educert_id         ");
        query.append("      )                         AS eduCertDesc    ");
        query.append("      ,x.course_comment         AS courseComment  ");
        query.append("      ,x.educert_id             AS eduCertId      ");
        query.append("      ,x.courselist_id          AS courseListId   ");
        query.append("FROM  TAEDUCOURSELIST x                           ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.courselist_id", eduMngCourseCommonDTO.getCourseListId());
        
        EduMngCourseDetailDTO eduMngCourseDetailDTO = 
                (EduMngCourseDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngCourseDetailDTO()));
        
        return eduMngCourseDetailDTO;
    }
    
    public int insertDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, EduMngCourseDetailDTO eduMngCourseDetailDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUCOURSELIST ( ");
        query.append("    comp_no                   ");
        query.append("    ,courselist_id            ");
        query.append("    ,description              ");
        query.append("    ,course_time              ");
        query.append("    ,is_use                   ");
        query.append("    ,REMARK                   ");
        query.append("    ,ord_no                   ");
        query.append("    ,educert_id               ");
        query.append("    ,course_comment           ");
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
        query.append(")                             ");

        objects = new Object[] {
                compNo
                ,eduMngCourseDetailDTO.getCourseListId()
                ,eduMngCourseDetailDTO.getCourseListDesc()
                ,eduMngCourseDetailDTO.getCourseTime()
                ,eduMngCourseDetailDTO.getIsUse()
                ,eduMngCourseDetailDTO.getRemark()
                ,eduMngCourseDetailDTO.getOrdNo()
                ,eduMngCourseDetailDTO.getEduCertId()
                ,eduMngCourseDetailDTO.getCourseComment()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, EduMngCourseDetailDTO eduMngCourseDetailDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE                        ");
        query.append("      TAEDUCOURSELIST         ");
        query.append("SET                           ");
        query.append("      description         = ? ");
        query.append("      ,course_time        = ? ");
        query.append("      ,is_use             = ? ");
        query.append("      ,remark             = ? ");
        query.append("      ,ord_no             = ? ");
        query.append("      ,educert_id         = ? ");
        query.append("      ,course_comment     = ? ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no             = ? ");
        query.append("AND   courselist_id       = ? ");
        
        Object[] objects = new Object[] {
                eduMngCourseDetailDTO.getCourseListDesc()
                ,eduMngCourseDetailDTO.getCourseTime()
                ,eduMngCourseDetailDTO.getIsUse()
                ,eduMngCourseDetailDTO.getRemark()
                ,eduMngCourseDetailDTO.getOrdNo()
                ,eduMngCourseDetailDTO.getEduCertId()
                ,eduMngCourseDetailDTO.getCourseComment()
                ,user.getCompNo()
                ,eduMngCourseCommonDTO.getCourseListId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
