package enhance.kac.edu.course.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.course.dao.LovEduCourseTypeListDAO;
import enhance.kac.edu.course.dto.LovEduCourseTypeListDTO;
import enhance.kac.edu.course.service.LovEduCourseTypeListService;

/**
 * 교육훈련과정 교육종류 LOV ServiceImpl
 * @author  kyw
 * @version $Id: $
 * @since   1.0
 *
 * @spring.bean id="lovEduCourseTypeListServiceTarget"
 * @spring.txbn id="lovEduCourseTypeListService"
 * @spring.property name="lovEduCourseTypeListDAO" ref="lovEduCourseTypeListDAO"
 */
public class LovEduCourseTypeListServiceImpl implements LovEduCourseTypeListService
{
    private LovEduCourseTypeListDAO lovEduCourseTypeListDAO = null;
    
    public LovEduCourseTypeListDAO getLovEduCourseTypeListDAO()
    {
        return lovEduCourseTypeListDAO;
    }
    public void setLovEduCourseTypeListDAO(LovEduCourseTypeListDAO lovEduCourseTypeListDAO)
    {
        this.lovEduCourseTypeListDAO = lovEduCourseTypeListDAO;
    }

    public List findList(User loginUser, LovEduCourseTypeListDTO lovEduCourseTypeListDTO)
    {
        List resultList = null;
        resultList = lovEduCourseTypeListDAO.findList(loginUser, lovEduCourseTypeListDTO);
       
        return resultList;
    }
}