package enhance.kac.edu.hist.service.spring;

import common.bean.User;
import enhance.kac.edu.hist.dao.EduHistDetailDAO;
import enhance.kac.edu.hist.dto.EduHistDetailDTO;
import enhance.kac.edu.hist.form.EduHistDetailForm;
import enhance.kac.edu.hist.service.EduHistDetailService;

/**
 * 교육훈련기록 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="eduHistDetailServiceTarget"
 * @spring.txbn id="eduHistDetailService"
 * @spring.property name="eduHistDetailDAO" ref="eduHistDetailDAO"
 */
public class EduHistDetailServiceImpl implements EduHistDetailService
{
    private EduHistDetailDAO eduHistDetailDAO = null;
    
    public EduHistDetailDAO getEduHistDetailDAO() 
    {
		return eduHistDetailDAO;
	}

	public void setEduHistDetailDAO(EduHistDetailDAO eduHistDetailDAO) 
	{
		this.eduHistDetailDAO = eduHistDetailDAO;
	}

	public EduHistDetailDTO findDetail(EduHistDetailForm eduHistDetailForm, User user)throws Exception
    {
		String id = eduHistDetailForm.getEduHistCommonDTO().getEmpId();
		
        return eduHistDetailDAO.findDetail(user, id);
    }
}
