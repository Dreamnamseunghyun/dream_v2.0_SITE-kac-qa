package enhance.kac.fins.service.spring;

import enhance.kac.fins.dao.WorkFinsEquipDetailDAO;
import enhance.kac.fins.dto.WorkFinsEquipDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;
import enhance.kac.fins.service.WorkFinsEquipDetailService;

/**
 * 비행검사item - 상세
 * @author kim2107
 * @version $Id: WorkFinsEquipDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workFinsEquipDetailServiceTarget"
 * @spring.txbn id="workFinsEquipDetailService"
 * @spring.property name="workFinsEquipDetailDAO" ref="workFinsEquipDetailDAO"
 */
public class WorkFinsEquipDetailServiceImpl implements WorkFinsEquipDetailService
{
    private WorkFinsEquipDetailDAO workFinsEquipDetailDAO = null;
    
    public WorkFinsEquipDetailDAO getWorkFinsEquipDetailDAO() {
		return workFinsEquipDetailDAO;
	}

	public void setWorkFinsEquipDetailDAO(WorkFinsEquipDetailDAO workFinsEquipDetailDAO) {
		this.workFinsEquipDetailDAO = workFinsEquipDetailDAO;
	}

	public WorkFinsEquipDetailDTO findDetail(WorkFinsEquipListDTO workFinsEquipListDTO, WorkFinsCommonDTO workFinsCommonDTO)throws Exception
    {
        return workFinsEquipDetailDAO.findDetail(workFinsEquipListDTO, workFinsCommonDTO);
    }
    
	public int updateDetail(WorkFinsEquipDetailDTO workFinsEquipDetailDTO, WorkFinsCommonDTO workFinsCommonDTO) throws Exception
    {        
		workFinsEquipDetailDAO.deleteGarbageLocation(workFinsEquipDetailDTO, workFinsCommonDTO);
        return workFinsEquipDetailDAO.updateDetail(workFinsEquipDetailDTO, workFinsCommonDTO);
    }
	public int insertDetail(WorkFinsEquipDetailDTO workFinsEquipDetailDTO, WorkFinsCommonDTO workFinsCommonDTO) throws Exception
    {        
		workFinsEquipDetailDAO.deleteGarbageLocation(workFinsEquipDetailDTO, workFinsCommonDTO);
        return workFinsEquipDetailDAO.insertDetail( workFinsEquipDetailDTO, workFinsCommonDTO);
    }
}
