package enhance.kac.edu.mng.course.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;

/**
 * 교과목관리 - 목록 service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface EduMngCourseListService
{     
    public List findList(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user) throws IOException;     
    public String findTotalCount(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user) throws IOException;
}
