package enhance.kac.edu.course.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련 교범 - 목록 dao
 * @author  hyosung
 * @version  EduCourseManualListDAO$Id:$
 * @since   1.0
 */
public interface EduCourseManualListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildCommonDTO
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
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteApp(String id,String compNo);
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user);

   
}