package enhance.kac.edu.course.service.spring;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.edu.course.dao.EduCourseManualDetailDAO;
import enhance.kac.edu.course.dto.EduCourseManualCommonDTO;
import enhance.kac.edu.course.dto.EduCourseManualDetailDTO;
import enhance.kac.edu.course.service.EduCourseManualDetailService;

/**
 * 교육훈련과정 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseManualDetailServiceTarget"
 * @spring.txbn id="eduCourseManualDetailService"
 * @spring.property name="eduCourseManualDetailDAO" ref="eduCourseManualDetailDAO"
 * 
 */
public class EduCourseManualDetailServiceImpl implements EduCourseManualDetailService
{
    
    //교육훈련과정 DAO
    private EduCourseManualDetailDAO eduCourseManualDetailDAO=null;
    
    public EduCourseManualDetailDAO getEduCourseManualDetailDAO()
    {
        return eduCourseManualDetailDAO;
    }

    public void setEduCourseManualDetailDAO(EduCourseManualDetailDAO eduCourseManualDetailDAO)
    {
        this.eduCourseManualDetailDAO = eduCourseManualDetailDAO;
    }

    @Override
    public EduCourseManualDetailDTO findDetail(EduCourseManualCommonDTO eduCourseManualCommonDTO, User user) throws Exception
    {
       
        return eduCourseManualDetailDAO.findDetail(eduCourseManualCommonDTO, user);
    }

    @Override
    public int insertDetail(EduCourseManualDetailDTO eduCourseManualDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseManualDetailDAO.insertDetail(eduCourseManualDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(EduCourseManualDetailDTO eduCourseManualDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduCourseManualDetailDAO.updateDetail(eduCourseManualDetailDTO,loginUser);
    }
    
    @Override
    public int appProcess(AppReqDetailDTO appReqDetailDTO)
    {
        
        /**
         * apprType : EDUMANUAL
         * apprStatus : C(결재완료), D(결재반려)
         * objectId : KEY ID
         */
        return eduCourseManualDetailDAO.appProcess(appReqDetailDTO);
    }

}
