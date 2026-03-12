package dream.work.mng.service.spring;

import common.bean.User;
import dream.work.mng.dao.WorkMngBestDetailDAO;
import dream.work.mng.dto.WorkMngBestDetailDTO;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.service.WorkMngBestDetailService;

/**
 * 수범사례
 * @author kim2107
 * @version $Id: WorkMngBestDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngBestDetailServiceTarget"
 * @spring.txbn id="workMngBestDetailService"
 * @spring.property name="workMngBestDetailDAO" ref="workMngBestDetailDAO"
 */
public class WorkMngBestDetailServiceImpl implements WorkMngBestDetailService
{
    private WorkMngBestDetailDAO workMngBestDetailDAO = null;
    
    public WorkMngBestDetailDAO getWorkMngBestDetailDAO() {
		return workMngBestDetailDAO;
	}

	public void setWorkMngBestDetailDAO(WorkMngBestDetailDAO workMngBestDetailDAO) {
		this.workMngBestDetailDAO = workMngBestDetailDAO;
	}

	public WorkMngBestDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngBestListDTO workMngBestListDTO,User user)throws Exception
    {
        return workMngBestDetailDAO.findDetail(workMngCommonDTO, workMngBestListDTO,user);
    }
    
	public int updateDetail(WorkMngBestDetailDTO workMngBestDetailDTO, WorkMngCommonDTO workMngCommonDTO) throws Exception
    {        
        return workMngBestDetailDAO.updateDetail(workMngBestDetailDTO, workMngCommonDTO);
    }
	public int insertDetail(WorkMngBestDetailDTO workMngBestDetailDTO, WorkMngCommonDTO workMngCommonDTO) throws Exception
    {        
        return workMngBestDetailDAO.insertDetail( workMngBestDetailDTO, workMngCommonDTO);
    }
}
