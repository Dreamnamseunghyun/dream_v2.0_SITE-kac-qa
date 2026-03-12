package enhance.kac.edu.course.service.spring;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseDetailDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseDetailDTO;
import enhance.kac.edu.course.service.EduCourseDetailService;

/**
 * 교육훈련과정 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseDetailServiceTarget"
 * @spring.txbn id="eduCourseDetailService"
 * @spring.property name="eduCourseDetailDAO" ref="eduCourseDetailDAO"
 * 
 */
public class EduCourseDetailServiceImpl implements EduCourseDetailService
{
    
    //교육훈련과정 DAO
    private EduCourseDetailDAO eduCourseDetailDAO=null;
    
    public EduCourseDetailDAO getEduCourseDetailDAO()
    {
        return eduCourseDetailDAO;
    }

    public void setEduCourseDetailDAO(EduCourseDetailDAO eduCourseDetailDAO)
    {
        this.eduCourseDetailDAO = eduCourseDetailDAO;
    }

    @Override
    public EduCourseDetailDTO findDetail(EduCourseCommonDTO eduCourseCommonDTO, User user) throws Exception
    {
       
        return eduCourseDetailDAO.findDetail(eduCourseCommonDTO, user);
    }

    @Override
    public int insertDetail(EduCourseDetailDTO eduCourseDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseDetailDAO.insertDetail(eduCourseDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(EduCourseDetailDTO eduCourseDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseDetailDAO.updateDetail(eduCourseDetailDTO,loginUser);
    }

}
