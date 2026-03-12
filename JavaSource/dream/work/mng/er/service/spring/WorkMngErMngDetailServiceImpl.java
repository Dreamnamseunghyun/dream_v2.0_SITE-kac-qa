package dream.work.mng.er.service.spring;

import common.bean.User;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.er.dao.WorkMngErMngDetailDAO;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;
import dream.work.mng.er.service.WorkMngErMngDetailService;

/**
 * 지적사항
 * @author kim2107
 * @version $Id: WorkMngErMngDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngErMngDetailServiceTarget"
 * @spring.txbn id="workMngErMngDetailService"
 * @spring.property name="workMngErMngDetailDAO" ref="workMngErMngDetailDAO"
 */
public class WorkMngErMngDetailServiceImpl implements WorkMngErMngDetailService
{
    private WorkMngErMngDetailDAO workMngErMngDetailDAO = null;
    
    public WorkMngErMngDetailDAO getWorkMngErMngDetailDAO() {
		return workMngErMngDetailDAO;
	}

	public void setWorkMngErMngDetailDAO(WorkMngErMngDetailDAO workMngErMngDetailDAO) {
		this.workMngErMngDetailDAO = workMngErMngDetailDAO;
	}

	public WorkMngErDetailDTO findDetail(WorkMngErMngCommonDTO workMngErMngCommonDTO,User user)throws Exception
    {
        return workMngErMngDetailDAO.findDetail(workMngErMngCommonDTO,user);
    }
    
	public int updateDetail(WorkMngErDetailDTO workMngErDetailDTO) throws Exception
    {        
        return workMngErMngDetailDAO.updateDetail(workMngErDetailDTO);
    }
	
}
