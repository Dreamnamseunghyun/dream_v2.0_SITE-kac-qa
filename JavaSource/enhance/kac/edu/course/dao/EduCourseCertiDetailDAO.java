package enhance.kac.edu.course.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.course.dto.EduCourseCertiCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCertiDetailDTO;


/**
 * 교육훈련과정 자격증 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseCertiDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduCourseCertiDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public EduCourseCertiDetailDTO findDetail(EduCourseCertiCommonDTO eduCourseCertiCommonDTO, User user) throws Exception;
    
  
    public int insertDetail(EduCourseCertiDetailDTO eduCourseCertiDetailDTO, User loginUser)throws Exception;
    
    
    public int updateDetail(EduCourseCertiDetailDTO eduCourseCertiDetailDTO, User loginUser) throws Exception;
    
  
}