package enhance.kac.edu.course.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.course.dto.LovEduCourseListDTO;
import enhance.kac.edu.course.form.LovEduCourseListForm;

/**
 * 교육훈련과정 팝업 Service
 * @author  hyosung
 * @version $Id: LovEduCourseListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduCourseListService
{

    /**
     * 교육훈련
     * @author  hyosung
     * @version $Id: LovEduCourseListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
     * @since   1.0
     * 
     * @param lovEduCourseListDTO
     * @param loginUser
     * @param lovEduCourseListForm
     * @return
     */
    List findList(LovEduCourseListDTO lovEduCourseListDTO, User loginUser, LovEduCourseListForm lovEduCourseListForm);
     
    
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @param lovEduCourseListDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public String findTotalCount(LovEduCourseListDTO lovEduCourseListDTO,User user, LovEduCourseListForm lovEduCourseListForm);
}