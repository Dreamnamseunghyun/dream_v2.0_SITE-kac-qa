package dream.work.mng.service.spring;

import common.bean.User;
import dream.work.mng.dao.WorkMngErDetailDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.dto.WorkMngErListDTO;
import dream.work.mng.service.WorkMngErDetailService;

/**
 * 지적사항
 * @author kim2107
 * @version $Id: WorkMngErDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngErDetailServiceTarget"
 * @spring.txbn id="workMngErDetailService"
 * @spring.property name="workMngErDetailDAO" ref="workMngErDetailDAO"
 */
public class WorkMngErDetailServiceImpl implements WorkMngErDetailService
{
    private WorkMngErDetailDAO workMngErDetailDAO = null;
    
    public WorkMngErDetailDAO getWorkMngErDetailDAO() {
		return workMngErDetailDAO;
	}

	public void setWorkMngErDetailDAO(WorkMngErDetailDAO workMngErDetailDAO) {
		this.workMngErDetailDAO = workMngErDetailDAO;
	}

	public WorkMngErDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngErListDTO workMngErListDTO,User user)throws Exception
    {
        return workMngErDetailDAO.findDetail(workMngCommonDTO, workMngErListDTO,user);
    }
    
	public int updateDetail(WorkMngErDetailDTO workMngErDetailDTO, WorkMngCommonDTO workMngCommonDTO) throws Exception
    {        
        return workMngErDetailDAO.updateDetail(workMngErDetailDTO, workMngCommonDTO);
    }
	public int insertDetail(WorkMngErDetailDTO workMngErDetailDTO, WorkMngCommonDTO workMngCommonDTO) throws Exception
    {        
        return workMngErDetailDAO.insertDetail( workMngErDetailDTO, workMngCommonDTO);
    }
}
