package enhance.kac.edu.mng.dept.service.spring;

import common.bean.User;
import enhance.kac.edu.mng.dept.dao.EduMngDeptDetailDAO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptDetailDTO;
import enhance.kac.edu.mng.dept.service.EduMngDeptDetailService;

/**
 * 교육조직관리 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="eduMngDeptDetailServiceTarget"
 * @spring.txbn id="eduMngDeptDetailService"
 * @spring.property name="eduMngDeptDetailDAO" ref="eduMngDeptDetailDAO"
 */
public class EduMngDeptDetailServiceImpl implements EduMngDeptDetailService
{
    private EduMngDeptDetailDAO eduMngDeptDetailDAO = null;
    
    public EduMngDeptDetailDAO getEduMngDeptDetailDAO() {
		return eduMngDeptDetailDAO;
	}

	public void setEduMngDeptDetailDAO(EduMngDeptDetailDAO eduMngDeptDetailDAO) {
		this.eduMngDeptDetailDAO = eduMngDeptDetailDAO;
	}

	public EduMngDeptDetailDTO findDetail(EduMngDeptCommonDTO eduMngDeptCommonDTO, User user)throws Exception
    {
        return eduMngDeptDetailDAO.findDetail(eduMngDeptCommonDTO, user);
    }
    
	public int insertDetail(EduMngDeptDetailDTO eduMngDeptDetailDTO) throws Exception
    {        
        return eduMngDeptDetailDAO.insertDetail(eduMngDeptDetailDTO);
    }
	
	public int updateDetail(EduMngDeptDetailDTO eduMngDeptDetailDTO) throws Exception
    {        
        return eduMngDeptDetailDAO.updateDetail(eduMngDeptDetailDTO);
    }
	
	public String validDeptNo(EduMngDeptDetailDTO eduMngDeptDetailDTO) throws Exception
    {
        return eduMngDeptDetailDAO.validDeptNo(eduMngDeptDetailDTO);
    }
}
