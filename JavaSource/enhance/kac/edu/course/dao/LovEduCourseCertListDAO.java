package enhance.kac.edu.course.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.course.dto.LovEduCourseCertListDTO;

/**
 * 교육훈련 자격증 - 목록 dao
 * @author  hyosung
 * @version EduCourseCertiListDAO.java $Id:$
 * @since   1.0
 */
public interface LovEduCourseCertListDAO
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
    public List findList(LovEduCourseCertListDTO lovEduCourseCertListDTO, User user,Map<String, String> conditionMap);
    
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEduCourseCertListDTO
     * @param user
     * @return
     */

    public String findTotalCount(LovEduCourseCertListDTO lovEduCourseCertListDTO, User user);
}