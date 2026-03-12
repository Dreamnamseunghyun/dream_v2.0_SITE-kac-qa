package enhance.kac.edu.course.service;

import common.bean.User;
import enhance.kac.edu.course.dto.EduCourseContCommonDTO;
import enhance.kac.edu.course.dto.EduCourseContDetailDTO;


/**
 * 교육훈련과정 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduCourseContDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseContCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public EduCourseContDetailDTO findDetail(EduCourseContCommonDTO eduCourseContCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseContDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduCourseContDetailDTO eduCourseContDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseContDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduCourseContDetailDTO eduCourseContDetailDTO, User loginUser) throws Exception;

}
