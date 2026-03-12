package enhance.kac.edu.course.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.course.dto.LovEduCourseTypeListDTO;

/**
 * 교육훈련과정 교육종류 LOV - 목록 DAO
 * @author  kyw
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduCourseTypeListDAO
{
    public List findList(User loginUser, LovEduCourseTypeListDTO lovEduCourseTypeListDTO);
}