package enhance.kac.edu.course.service;

import common.bean.User;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseDetailDTO;


/**
 * 교육훈련과정 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduCourseDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public EduCourseDetailDTO findDetail(EduCourseCommonDTO eduCourseCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduCourseDetailDTO eduCourseDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduCourseDetailDTO eduCourseDetailDTO, User loginUser) throws Exception;

}
