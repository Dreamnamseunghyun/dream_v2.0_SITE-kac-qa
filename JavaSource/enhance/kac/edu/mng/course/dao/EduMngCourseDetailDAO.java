package enhance.kac.edu.mng.course.dao;

import common.bean.User;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;
import enhance.kac.edu.mng.course.dto.EduMngCourseDetailDTO;

/**
 * 교과목관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface EduMngCourseDetailDAO
{
    public EduMngCourseDetailDTO findDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user);
    
    public int insertDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, EduMngCourseDetailDTO eduMngCourseDetailDTO, User user) throws Exception;
    public int updateDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, EduMngCourseDetailDTO eduMngCourseDetailDTO, User user) throws Exception;
}
