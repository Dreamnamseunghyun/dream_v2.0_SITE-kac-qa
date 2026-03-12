package enhance.kac.edu.mng.course.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.course.dao.EduMngCourseListDAO;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;
import enhance.kac.edu.mng.course.service.EduMngCourseListService;

/**
 * 교과목관리 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduMngCourseListServiceTarget"
 * @spring.txbn id="eduMngCourseListService"
 * @spring.property name="eduMngCourseListDAO" ref="eduMngCourseListDAO"
 */
public class EduMngCourseListServiceImpl implements EduMngCourseListService
{
    private EduMngCourseListDAO eduMngCourseListDAO = null;

    public EduMngCourseListDAO getEduMngCourseListDAO() 
    {
		return eduMngCourseListDAO;
	}

	public void setEduMngCourseListDAO(EduMngCourseListDAO eduMngCourseListDAO) 
	{
		this.eduMngCourseListDAO = eduMngCourseListDAO;
	}

	public List findList(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user) throws IOException
    {      
        return eduMngCourseListDAO.findList(eduMngCourseCommonDTO, user);
    }

    public String findTotalCount(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user) throws IOException
    {
        return eduMngCourseListDAO.findTotalCount(eduMngCourseCommonDTO, user);
    }
}
