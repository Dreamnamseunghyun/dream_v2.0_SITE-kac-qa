package enhance.kac.edu.course.service.spring;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseCertiDetailDAO;
import enhance.kac.edu.course.dto.EduCourseCertiCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCertiDetailDTO;
import enhance.kac.edu.course.service.EduCourseCertiDetailService;

/**
 * 교육훈련과정 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseCertiDetailServiceTarget"
 * @spring.txbn id="eduCourseCertiDetailService"
 * @spring.property name="eduCourseCertiDetailDAO" ref="eduCourseCertiDetailDAO"
 * 
 */
public class EduCourseCertiDetailServiceImpl implements EduCourseCertiDetailService
{
    
    //교육훈련과정 DAO
    private EduCourseCertiDetailDAO eduCourseCertiDetailDAO=null;
    
    public EduCourseCertiDetailDAO getEduCourseCertiDetailDAO()
    {
        return eduCourseCertiDetailDAO;
    }

    public void setEduCourseCertiDetailDAO(EduCourseCertiDetailDAO eduCourseCertiDetailDAO)
    {
        this.eduCourseCertiDetailDAO = eduCourseCertiDetailDAO;
    }

    @Override
    public EduCourseCertiDetailDTO findDetail(EduCourseCertiCommonDTO eduCourseCertiCommonDTO, User user) throws Exception
    {
       
        return eduCourseCertiDetailDAO.findDetail(eduCourseCertiCommonDTO, user);
    }

    @Override
    public int insertDetail(EduCourseCertiDetailDTO eduCourseCertiDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseCertiDetailDAO.insertDetail(eduCourseCertiDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(EduCourseCertiDetailDTO eduCourseCertiDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseCertiDetailDAO.updateDetail(eduCourseCertiDetailDTO,loginUser);
    }

}
