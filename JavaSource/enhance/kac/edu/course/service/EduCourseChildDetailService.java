package enhance.kac.edu.course.service;

import common.bean.User;
import enhance.kac.edu.course.dto.EduCourseChildCommonDTO;
import enhance.kac.edu.course.dto.EduCourseChildDetailDTO;


/**
 * 교육훈련과정 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduCourseChildDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public EduCourseChildDetailDTO findDetail(EduCourseChildCommonDTO eduCourseChildCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduCourseChildDetailDTO eduCourseChildDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduCourseChildDetailDTO eduCourseChildDetailDTO, User loginUser) throws Exception;

}
