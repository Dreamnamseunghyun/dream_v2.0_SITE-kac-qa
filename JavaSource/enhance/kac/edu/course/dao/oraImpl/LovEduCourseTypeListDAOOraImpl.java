package enhance.kac.edu.course.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.LovEduCourseTypeListDAO;
import enhance.kac.edu.course.dto.LovEduCourseTypeListDTO;

/**
 * 교육훈련과정 교육종류 LOV DAOImpl
 * @author  kyw
 * @version LovEduCourseTypeListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduCourseTypeListDAOTarget"
 * @spring.txbn id="lovEduCourseTypeListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduCourseTypeListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduCourseTypeListDAO
{
    public List findList(User loginUser, LovEduCourseTypeListDTO lovEduCourseTypeListDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       '' seqNo                                           ");
        query.append("       ,cdsysd_no code                                    ");
        query.append("       ,NVL((SELECT                                       ");
        query.append("                   aa.key_name                            ");
        query.append("             FROM  TALANG aa                              ");
        query.append("             WHERE 1=1                                    ");
        query.append("             AND   aa.lang = '"+loginUser.getLangId()+"'  ");
        query.append("             AND   x.key_type = aa.key_type               ");
        query.append("             AND   x.key_no = aa.key_no), x.description   ");
        query.append("       ) AS description                                   ");
        query.append("FROM   TACDSYSD x                                         ");
        query.append("WHERE  1=1                                                ");
        query.append("AND    cdsysm_id IN (SELECT                               ");
        query.append("                           cdsysm_id                      ");
        query.append("                    FROM   TACDSYSM                       ");
        query.append("                    WHERE  1=1                            ");
        query.append("                    AND    list_type='EDUCRSLST_TYPE'     ");
        query.append("                    )                                     ");
        query.getAndQuery("is_use", "Y");
        query.append("ORDER BY ord_no                                           ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}