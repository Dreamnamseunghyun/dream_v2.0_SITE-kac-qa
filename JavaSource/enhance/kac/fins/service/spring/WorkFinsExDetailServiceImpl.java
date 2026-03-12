package enhance.kac.fins.service.spring;

import enhance.kac.fins.dao.WorkFinsExDetailDAO;
import enhance.kac.fins.dto.WorkFinsExDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;
import enhance.kac.fins.service.WorkFinsExDetailService;

/**
 * 비행검사item - 상세
 * @author kim2107
 * @version $Id: WorkFinsExDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workFinsExDetailServiceTarget"
 * @spring.txbn id="workFinsExDetailService"
 * @spring.property name="workFinsExDetailDAO" ref="workFinsExDetailDAO"
 */
public class WorkFinsExDetailServiceImpl implements WorkFinsExDetailService
{
    private WorkFinsExDetailDAO workFinsExDetailDAO = null;
    
    public WorkFinsExDetailDAO getWorkFinsExDetailDAO() {
		return workFinsExDetailDAO;
	}

	public void setWorkFinsExDetailDAO(WorkFinsExDetailDAO workFinsExDetailDAO) {
		this.workFinsExDetailDAO = workFinsExDetailDAO;
	}

	public WorkFinsExDetailDTO findDetail(WorkFinsExListDTO workFinsExListDTO, WorkFinsCommonDTO workFinsCommonDTO)throws Exception
    {
        return workFinsExDetailDAO.findDetail(workFinsExListDTO, workFinsCommonDTO);
    }
    
	public int updateDetail(WorkFinsExDetailDTO workFinsExDetailDTO, WorkFinsCommonDTO workFinsCommonDTO) throws Exception
    {        
		workFinsExDetailDAO.deleteGarbageLocation(workFinsExDetailDTO, workFinsCommonDTO);
        return workFinsExDetailDAO.updateDetail(workFinsExDetailDTO, workFinsCommonDTO);
    }
	public int insertDetail(WorkFinsExDetailDTO workFinsExDetailDTO, WorkFinsCommonDTO workFinsCommonDTO) throws Exception
    {        
		workFinsExDetailDAO.deleteGarbageLocation(workFinsExDetailDTO, workFinsCommonDTO);
        return workFinsExDetailDAO.insertDetail( workFinsExDetailDTO, workFinsCommonDTO);
    }
}
