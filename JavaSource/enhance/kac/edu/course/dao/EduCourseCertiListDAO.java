package enhance.kac.edu.course.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련 자격증 - 목록 dao
 * @author  hyosung
 * @version EduCourseCertiListDAO.java $Id:$
 * @since   1.0
 */
public interface EduCourseCertiListDAO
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
    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user);
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id,String compNo);
   
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user);

   
}