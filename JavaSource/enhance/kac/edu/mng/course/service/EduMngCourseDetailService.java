package enhance.kac.edu.mng.course.service;

import common.bean.User;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;
import enhance.kac.edu.mng.course.dto.EduMngCourseDetailDTO;

/**
 * 교과목관리 - 상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface EduMngCourseDetailService
{    
    public EduMngCourseDetailDTO findDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user)throws Exception;
    
    public int insertDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, EduMngCourseDetailDTO eduMngCourseDetailDTO, User user)throws Exception;
    public int updateDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, EduMngCourseDetailDTO eduMngCourseDetailDTO, User user)throws Exception;
}
