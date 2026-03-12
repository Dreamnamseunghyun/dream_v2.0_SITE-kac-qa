package enhance.kac.edu.course.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseDetailDTO;


/**
 * 교육훈련과정  - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduCourseDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public EduCourseDetailDTO findDetail(EduCourseCommonDTO eduCourseCommonDTo, User user) throws Exception;
    
  
    public int insertDetail(EduCourseDetailDTO eduCourseDetailDTO, User loginUser)throws Exception;
    
    
    public int updateDetail(EduCourseDetailDTO eduCourseDetailDTO, User loginUser) throws Exception;
    
  
}