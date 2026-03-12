package enhance.kac.edu.course.service.spring;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseContDetailDAO;
import enhance.kac.edu.course.dto.EduCourseContCommonDTO;
import enhance.kac.edu.course.dto.EduCourseContDetailDTO;
import enhance.kac.edu.course.service.EduCourseContDetailService;

/**
 * 교육훈련과정 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseContDetailServiceTarget"
 * @spring.txbn id="eduCourseContDetailService"
 * @spring.property name="eduCourseContDetailDAO" ref="eduCourseContDetailDAO"
 * 
 */
public class EduCourseContDetailServiceImpl implements EduCourseContDetailService
{
    
    //교육훈련과정 DAO
    private EduCourseContDetailDAO eduCourseContDetailDAO=null;
    
    public EduCourseContDetailDAO getEduCourseContDetailDAO()
    {
        return eduCourseContDetailDAO;
    }

    public void setEduCourseContDetailDAO(EduCourseContDetailDAO eduCourseContDetailDAO)
    {
        this.eduCourseContDetailDAO = eduCourseContDetailDAO;
    }

    @Override
    public EduCourseContDetailDTO findDetail(EduCourseContCommonDTO eduCourseContCommonDTO, User user) throws Exception
    {
       
        return eduCourseContDetailDAO.findDetail(eduCourseContCommonDTO, user);
    }

    @Override
    public int insertDetail(EduCourseContDetailDTO eduCourseContDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseContDetailDAO.insertDetail(eduCourseContDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(EduCourseContDetailDTO eduCourseContDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseContDetailDAO.updateDetail(eduCourseContDetailDTO,loginUser);
    }

}
