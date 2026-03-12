package enhance.kac.edu.mng.course.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.mng.course.dto.LovEduMngCourseListDTO;

/**
 * 교과목관리 LOV - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface LovEduMngCourseListDAO
{
    public List findList(LovEduMngCourseListDTO lovEduMngCourseListDTO, User user,Map<String, String> conditionMap);
}
