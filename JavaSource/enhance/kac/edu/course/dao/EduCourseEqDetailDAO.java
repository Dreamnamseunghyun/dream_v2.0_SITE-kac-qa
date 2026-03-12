package enhance.kac.edu.course.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.course.dto.EduCourseEqCommonDTO;
import enhance.kac.edu.course.dto.EduCourseEqDetailDTO;


/**
 * 교육훈련과정  -설비 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseEqDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduCourseEqDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public EduCourseEqDetailDTO findDetail(EduCourseEqCommonDTO eduCourseEqCommonDTo, User user) throws Exception;
    
  
    public int insertDetail(EduCourseEqDetailDTO eduCourseEqDetailDTO, User loginUser)throws Exception;
    
    
    public int updateDetail(EduCourseEqDetailDTO eduCourseEqDetailDTO, User loginUser) throws Exception;
    
  
}