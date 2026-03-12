package enhance.kac.edu.course.service.spring;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseEqDetailDAO;
import enhance.kac.edu.course.dto.EduCourseEqCommonDTO;
import enhance.kac.edu.course.dto.EduCourseEqDetailDTO;
import enhance.kac.edu.course.service.EduCourseEqDetailService;

/**
 * 교육훈련과정 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseEqDetailServiceTarget"
 * @spring.txbn id="eduCourseEqDetailService"
 * @spring.property name="eduCourseEqDetailDAO" ref="eduCourseEqDetailDAO"
 * 
 */
public class EduCourseEqDetailServiceImpl implements EduCourseEqDetailService
{
    
    //교육훈련과정 DAO
    private EduCourseEqDetailDAO eduCourseEqDetailDAO=null;
    
    public EduCourseEqDetailDAO getEduCourseEqDetailDAO()
    {
        return eduCourseEqDetailDAO;
    }

    public void setEduCourseEqDetailDAO(EduCourseEqDetailDAO eduCourseEqDetailDAO)
    {
        this.eduCourseEqDetailDAO = eduCourseEqDetailDAO;
    }

    @Override
    public EduCourseEqDetailDTO findDetail(EduCourseEqCommonDTO eduCourseEqCommonDTO, User user) throws Exception
    {
       
        return eduCourseEqDetailDAO.findDetail(eduCourseEqCommonDTO, user);
    }

    @Override
    public int insertDetail(EduCourseEqDetailDTO eduCourseEqDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseEqDetailDAO.insertDetail(eduCourseEqDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(EduCourseEqDetailDTO eduCourseEqDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseEqDetailDAO.updateDetail(eduCourseEqDetailDTO,loginUser);
    }

}
