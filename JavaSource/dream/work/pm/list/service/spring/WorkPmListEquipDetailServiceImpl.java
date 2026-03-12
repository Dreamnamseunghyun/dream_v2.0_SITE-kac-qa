package dream.work.pm.list.service.spring;

import dream.work.pm.list.dao.WorkPmListEquipDetailDAO;
import dream.work.pm.list.dto.WorkPmListEquipDetailDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.service.WorkPmListEquipDetailService;

/**
 * 예방설비
 * @author kim21017
 * @version $Id: WorkPmListEquipDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmListEquipDetailServiceTarget"
 * @spring.txbn id="workPmListEquipDetailService"
 * @spring.property name="workPmListEquipDetailDAO" ref="workPmListEquipDetailDAO"
 */
public class WorkPmListEquipDetailServiceImpl implements WorkPmListEquipDetailService
{
    private WorkPmListEquipDetailDAO workPmListEquipDetailDAO = null;
    
    public WorkPmListEquipDetailDAO getWorkPmListEquipDetailDAO() {
		return workPmListEquipDetailDAO;
	}

	public void setWorkPmListEquipDetailDAO(WorkPmListEquipDetailDAO workPmListEquipDetailDAO) {
		this.workPmListEquipDetailDAO = workPmListEquipDetailDAO;
	}

	public WorkPmListEquipDetailDTO findDetail(String pmId, String pmEquipId, String compNo)throws Exception
    {
        return workPmListEquipDetailDAO.findDetail(pmId, pmEquipId, compNo);
    }
    
	public int updateDetail(WorkPmListEquipDetailDTO workPmListEquipDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO) throws Exception
    {       
		workPmListEquipDetailDAO.updateEqlocId(workPmListEquipDetailDTO, maPmMstrCommonDTO);
        return workPmListEquipDetailDAO.updateDetail(workPmListEquipDetailDTO, maPmMstrCommonDTO);
    }
	public int insertDetail(WorkPmListEquipDetailDTO workPmListEquipDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO) throws Exception
    {   
		workPmListEquipDetailDAO.updateEqlocId(workPmListEquipDetailDTO, maPmMstrCommonDTO);
        return workPmListEquipDetailDAO.insertDetail( workPmListEquipDetailDTO, maPmMstrCommonDTO);
    }
}
