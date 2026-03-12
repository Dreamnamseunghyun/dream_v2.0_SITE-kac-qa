package enhance.kac.edu.course.service;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.edu.course.dto.EduCourseManualCommonDTO;
import enhance.kac.edu.course.dto.EduCourseManualDetailDTO;


/**
 * 교육훈련과정 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduCourseManualDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseManualCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public EduCourseManualDetailDTO findDetail(EduCourseManualCommonDTO eduCourseManualCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseManualDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduCourseManualDetailDTO eduCourseManualDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseManualDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduCourseManualDetailDTO eduCourseManualDetailDTO, User loginUser) throws Exception;

    /**
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param appReqDetailDTO
     * @return
     */
    public int appProcess(AppReqDetailDTO appReqDetailDTO);
}
