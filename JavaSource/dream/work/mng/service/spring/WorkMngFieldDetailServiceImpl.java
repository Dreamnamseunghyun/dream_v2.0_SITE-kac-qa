package dream.work.mng.service.spring;

import common.bean.User;
import dream.work.mng.dao.WorkMngFieldDetailDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;
import dream.work.mng.service.WorkMngFieldDetailService;

/**
 * 현장
 * @author kim2107
 * @version $Id: WorkMngFieldDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngFieldDetailServiceTarget"
 * @spring.txbn id="workMngFieldDetailService"
 * @spring.property name="workMngFieldDetailDAO" ref="workMngFieldDetailDAO"
 */
public class WorkMngFieldDetailServiceImpl implements WorkMngFieldDetailService
{
    private WorkMngFieldDetailDAO workMngFieldDetailDAO = null;
    
    public WorkMngFieldDetailDAO getWorkMngFieldDetailDAO() {
		return workMngFieldDetailDAO;
	}

	public void setWorkMngFieldDetailDAO(WorkMngFieldDetailDAO workMngFieldDetailDAO) {
		this.workMngFieldDetailDAO = workMngFieldDetailDAO;
	}

	public WorkMngFieldDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngFieldListDTO workMngFieldListDTO,User user)throws Exception
    {
        return workMngFieldDetailDAO.findDetail(workMngCommonDTO, workMngFieldListDTO,user);
    }
    
	public int updateDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngCommonDTO workMngCommonDTO) throws Exception
    {        
        return workMngFieldDetailDAO.updateDetail(workMngFieldDetailDTO, workMngCommonDTO);
    }
	public int insertDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngCommonDTO workMngCommonDTO) throws Exception
    {        
        return workMngFieldDetailDAO.insertDetail( workMngFieldDetailDTO, workMngCommonDTO);
    }
}
