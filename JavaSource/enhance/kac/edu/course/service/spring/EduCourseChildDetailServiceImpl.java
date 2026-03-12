package enhance.kac.edu.course.service.spring;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseChildDetailDAO;
import enhance.kac.edu.course.dto.EduCourseChildCommonDTO;
import enhance.kac.edu.course.dto.EduCourseChildDetailDTO;
import enhance.kac.edu.course.service.EduCourseChildDetailService;

/**
 * 교육훈련과정 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseChildDetailServiceTarget"
 * @spring.txbn id="eduCourseChildDetailService"
 * @spring.property name="eduCourseChildDetailDAO" ref="eduCourseChildDetailDAO"
 * 
 */
public class EduCourseChildDetailServiceImpl implements EduCourseChildDetailService
{
    
    //교육훈련과정 DAO
    private EduCourseChildDetailDAO eduCourseChildDetailDAO=null;
    
    public EduCourseChildDetailDAO getEduCourseChildDetailDAO()
    {
        return eduCourseChildDetailDAO;
    }

    public void setEduCourseChildDetailDAO(EduCourseChildDetailDAO eduCourseChildDetailDAO)
    {
        this.eduCourseChildDetailDAO = eduCourseChildDetailDAO;
    }

    @Override
    public EduCourseChildDetailDTO findDetail(EduCourseChildCommonDTO eduCourseChildCommonDTO, User user) throws Exception
    {
       
        return eduCourseChildDetailDAO.findDetail(eduCourseChildCommonDTO, user);
    }

    @Override
    public int insertDetail(EduCourseChildDetailDTO eduCourseChildDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseChildDetailDAO.insertDetail(eduCourseChildDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(EduCourseChildDetailDTO eduCourseChildDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseChildDetailDAO.updateDetail(eduCourseChildDetailDTO,loginUser);
    }

}
