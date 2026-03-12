package enhance.kac.edu.mng.course.service.spring;

import common.bean.User;
import enhance.kac.edu.mng.course.dao.EduMngCourseDetailDAO;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;
import enhance.kac.edu.mng.course.dto.EduMngCourseDetailDTO;
import enhance.kac.edu.mng.course.service.EduMngCourseDetailService;

/**
 * 교과목관리 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="eduMngCourseDetailServiceTarget"
 * @spring.txbn id="eduMngCourseDetailService"
 * @spring.property name="eduMngCourseDetailDAO" ref="eduMngCourseDetailDAO"
 */
public class EduMngCourseDetailServiceImpl implements EduMngCourseDetailService
{
    private EduMngCourseDetailDAO eduMngCourseDetailDAO = null;
    
    public EduMngCourseDetailDAO getEduMngCourseDetailDAO() 
    {
		return eduMngCourseDetailDAO;
	}

	public void setEduMngCourseDetailDAO(EduMngCourseDetailDAO eduMngCourseDetailDAO) 
	{
		this.eduMngCourseDetailDAO = eduMngCourseDetailDAO;
	}

	public EduMngCourseDetailDTO findDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, User user)throws Exception
    {
        return eduMngCourseDetailDAO.findDetail(eduMngCourseCommonDTO, user);
    }
	
	public int insertDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, EduMngCourseDetailDTO eduMngCourseDetailDTO, User user) throws Exception 
	{
	    int rtnValue = 0; 
	    
	    eduMngCourseDetailDAO.insertDetail(eduMngCourseCommonDTO, eduMngCourseDetailDTO, user);
	    
	    return rtnValue;
	}
	
	public int updateDetail(EduMngCourseCommonDTO eduMngCourseCommonDTO, EduMngCourseDetailDTO eduMngCourseDetailDTO, User user) throws Exception 
	{
	    int rtnValue = 0; 
	    
	    eduMngCourseDetailDAO.updateDetail(eduMngCourseCommonDTO, eduMngCourseDetailDTO, user);
	    
	    return rtnValue;
	}
}
