package enhance.kac.edu.course.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.course.dto.LovEduCourseTypeListDTO;

/**
 * 교육훈련과정 교육종류 LOV Service
 * @author  kyw
 * @version $Id: $
 * @since   1.0
 *
 */
public interface LovEduCourseTypeListService
{
    List findList(User loginUser, LovEduCourseTypeListDTO lovEduCourseTypeListDTO);
}