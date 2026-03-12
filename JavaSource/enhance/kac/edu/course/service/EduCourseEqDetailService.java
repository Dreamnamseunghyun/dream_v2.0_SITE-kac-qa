package enhance.kac.edu.course.service;

import common.bean.User;
import enhance.kac.edu.course.dto.EduCourseEqCommonDTO;
import enhance.kac.edu.course.dto.EduCourseEqDetailDTO;


/**
 * 교육훈련과정 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduCourseEqDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseEqCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public EduCourseEqDetailDTO findDetail(EduCourseEqCommonDTO eduCourseEqCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseEqDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduCourseEqDetailDTO eduCourseEqDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseEqDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduCourseEqDetailDTO eduCourseEqDetailDTO, User loginUser) throws Exception;

}
