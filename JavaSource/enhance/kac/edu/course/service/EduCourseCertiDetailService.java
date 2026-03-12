package enhance.kac.edu.course.service;

import common.bean.User;
import enhance.kac.edu.course.dto.EduCourseCertiCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCertiDetailDTO;


/**
 * 교육훈련과정 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduCourseCertiDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCertiCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public EduCourseCertiDetailDTO findDetail(EduCourseCertiCommonDTO eduCourseCertiCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCertiDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduCourseCertiDetailDTO eduCourseCertiDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCertiDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduCourseCertiDetailDTO eduCourseCertiDetailDTO, User loginUser) throws Exception;

}
