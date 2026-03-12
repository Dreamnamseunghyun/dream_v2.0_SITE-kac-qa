package enhance.kac.edu.hist.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.service.EduHistUsrworkListService;
import enhance.kac.edu.hist.dao.EduHistUsrworkListDAO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrworkListDTO;
import enhance.kac.edu.hist.form.EduHistUsrworkListForm;

/**
 * 교육훈련기록 업무이력 목록
 * @author kim21017
 * @version $Id: EduHistUsrworkListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduHistUsrworkListServiceTarget"
 * @spring.txbn id="eduHistUsrworkListService"
 * @spring.property name="eduHistUsrworkListDAO" ref="eduHistUsrworkListDAO"
 */
public class EduHistUsrworkListServiceImpl implements EduHistUsrworkListService
{
    private EduHistUsrworkListDAO eduHistUsrworkListDAO = null;

	public EduHistUsrworkListDAO getEduHistUsrworkListDAO() {
		return eduHistUsrworkListDAO;
	}

	public void setEduHistUsrworkListDAO(EduHistUsrworkListDAO eduHistUsrworkListDAO) {
		this.eduHistUsrworkListDAO = eduHistUsrworkListDAO;
	}
	
	public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrworkListDTO eduHistUsrworkListDTO, User loginUser)
    {      
        return eduHistUsrworkListDAO.findList(eduHistCommonDTO, eduHistUsrworkListDTO, loginUser);
    }
	
	public int deleteList(EduHistUsrworkListForm eduHistUsrworkListForm, User loginUser) throws Exception{
        int result = 0;
        
        String[] deleteRows = eduHistUsrworkListForm.getDeleteRows();
        String empId = eduHistUsrworkListForm.getEduHistCommonDTO().getEmpId();
        String compNo = loginUser.getCompNo();

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
            	result += eduHistUsrworkListDAO.deleteUsrplan(id, empId, compNo);
            	result += eduHistUsrworkListDAO.deleteUsrcert(id, empId, compNo);
            	result += eduHistUsrworkListDAO.deleteList(id, compNo);
            }
        
        return result;
    }
}

