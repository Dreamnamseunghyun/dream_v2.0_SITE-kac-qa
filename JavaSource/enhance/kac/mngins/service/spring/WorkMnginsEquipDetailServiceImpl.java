package enhance.kac.mngins.service.spring;

import enhance.kac.mngins.dao.WorkMnginsEquipDetailDAO;
import enhance.kac.mngins.dto.WorkMnginsEquipDetailDTO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;
import enhance.kac.mngins.service.WorkMnginsEquipDetailService;

/**
 * 관리검사item - 상세
 * @author kim2107
 * @version $Id: WorkMnginsEquipDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMnginsEquipDetailServiceTarget"
 * @spring.txbn id="workMnginsEquipDetailService"
 * @spring.property name="workMnginsEquipDetailDAO" ref="workMnginsEquipDetailDAO"
 */
public class WorkMnginsEquipDetailServiceImpl implements WorkMnginsEquipDetailService
{
    private WorkMnginsEquipDetailDAO workMnginsEquipDetailDAO = null;
    
    public WorkMnginsEquipDetailDAO getWorkMnginsEquipDetailDAO() {
		return workMnginsEquipDetailDAO;
	}

	public void setWorkMnginsEquipDetailDAO(WorkMnginsEquipDetailDAO workMnginsEquipDetailDAO) {
		this.workMnginsEquipDetailDAO = workMnginsEquipDetailDAO;
	}

	public WorkMnginsEquipDetailDTO findDetail(WorkMnginsEquipListDTO workMnginsEquipListDTO, WorkMnginsCommonDTO workMnginsCommonDTO)throws Exception
    {
        return workMnginsEquipDetailDAO.findDetail(workMnginsEquipListDTO, workMnginsCommonDTO);
    }
    
	public int updateDetail(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO, WorkMnginsCommonDTO workMnginsCommonDTO) throws Exception
    {        
		workMnginsEquipDetailDAO.deleteGarbageLocation(workMnginsEquipDetailDTO, workMnginsCommonDTO);
        return workMnginsEquipDetailDAO.updateDetail(workMnginsEquipDetailDTO, workMnginsCommonDTO);
    }
	public int insertDetail(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO, WorkMnginsCommonDTO workMnginsCommonDTO) throws Exception
    {        
		workMnginsEquipDetailDAO.deleteGarbageLocation(workMnginsEquipDetailDTO, workMnginsCommonDTO);
        return workMnginsEquipDetailDAO.insertDetail( workMnginsEquipDetailDTO, workMnginsCommonDTO);
    }
}
