package enhance.kac.edu.course.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.edu.course.dto.EduCourseManualCommonDTO;
import enhance.kac.edu.course.dto.EduCourseManualDetailDTO;


/**
 * 교육훈련과정  -교범 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseManualDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduCourseManualDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public EduCourseManualDetailDTO findDetail(EduCourseManualCommonDTO eduCourseManualCommonDTO, User user) throws Exception;
    
  
    public int insertDetail(EduCourseManualDetailDTO eduCourseManualDetailDTO, User loginUser)throws Exception;
    
    
    public int updateDetail(EduCourseManualDetailDTO eduCourseManualDetailDTO, User loginUser) throws Exception;
    //결재
    public int appProcess(AppReqDetailDTO appReqDetailDTO);
}