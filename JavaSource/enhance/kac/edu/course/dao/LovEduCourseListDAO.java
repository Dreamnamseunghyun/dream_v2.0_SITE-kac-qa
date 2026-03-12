package enhance.kac.edu.course.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.course.dto.LovEduCourseListDTO;

/**
 * 교육훈련과정 LOV - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduCourseListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @return List
     */
    public List findList(LovEduCourseListDTO lovEduCourseListDTO, User user,Map<String, String> conditionMap);
    
    
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEduCourseListDTO
     * @param user
     * @return
     */

    public String findTotalCount(LovEduCourseListDTO lovEduCourseListDTO, User user,Map<String, String> conditionMap);
   
}