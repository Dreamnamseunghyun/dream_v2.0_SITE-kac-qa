package enhance.kac.edu.mng.course.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.course.dto.LovEduMngCourseListDTO;
import enhance.kac.edu.mng.course.form.LovEduMngCourseListForm;

/**
 * 교과목관리 팝업 Service
 * @author  hyosung
 * @version $Id: LovEduMngCourseListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduMngCourseListService
{
    List findList(LovEduMngCourseListDTO lovEduMngCourseListDTO, User loginUser, LovEduMngCourseListForm lovEduMngCourseListForm);
}
