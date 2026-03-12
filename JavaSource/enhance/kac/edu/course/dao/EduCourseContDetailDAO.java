package enhance.kac.edu.course.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.course.dto.EduCourseContCommonDTO;
import enhance.kac.edu.course.dto.EduCourseContDetailDTO;


/**
 * 교육훈련과정  교과목- 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseContDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduCourseContDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public EduCourseContDetailDTO findDetail(EduCourseContCommonDTO eduCourseContCommonDTO, User user) throws Exception;
    
  
    public int insertDetail(EduCourseContDetailDTO eduCourseContDetailDTO, User loginUser)throws Exception;
    
    
    public int updateDetail(EduCourseContDetailDTO eduCourseContDetailDTO, User loginUser) throws Exception;
    
  
}