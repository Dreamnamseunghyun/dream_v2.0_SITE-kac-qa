package enhance.kac.edu.course.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.course.dto.EduCourseChildCommonDTO;
import enhance.kac.edu.course.dto.EduCourseChildDetailDTO;


/**
 * 교육훈련과정  입교가능- 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseChildDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduCourseChildDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public EduCourseChildDetailDTO findDetail(EduCourseChildCommonDTO eduCourseChildCommonDTO, User user) throws Exception;
    
  
    public int insertDetail(EduCourseChildDetailDTO eduCourseChildDetailDTO, User loginUser)throws Exception;
    
    
    public int updateDetail(EduCourseChildDetailDTO eduCourseChildDetailDTO, User loginUser) throws Exception;
    
  
}