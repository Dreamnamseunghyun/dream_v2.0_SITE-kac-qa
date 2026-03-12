package enhance.kac.edu.mng.course.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.course.dao.LovEduMngCourseListDAO;
import enhance.kac.edu.mng.course.dto.LovEduMngCourseListDTO;

/**
 * 교과목관리 - LOV dao
 * @author  hyosung
 * @version LovEduMngCourseListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduMngCourseListDAOTarget"
 * @spring.txbn id="lovEduMngCourseListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduMngCourseListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduMngCourseListDAO
{
    public List findList(LovEduMngCourseListDTO lovEduMngCourseListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("      x.description             AS courseListDesc ");
        query.append("      ,x.course_time            AS courseTime     ");
        query.append("      ,x.is_use                 AS isUse          ");
        query.append("      ,x.courselist_id          AS courseListId   ");
        query.append("FROM  TAEDUCOURSELIST x                           ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.is_use = 'Y'                              ");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getLikeQuery("x.description", lovEduMngCourseListDTO.getCourseListDesc());
        query.append("ORDER BY x.courselist_id                          ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}
