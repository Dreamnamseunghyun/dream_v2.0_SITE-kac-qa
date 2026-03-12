package dream.work.rpt.ptcost.service.spring;

import java.util.List;

import dream.work.rpt.ptcost.dao.WorkRptPtcostListDAO;
import dream.work.rpt.ptcost.dto.WorkRptPtcostListDTO;
import dream.work.rpt.ptcost.service.WorkRptPtcostListService;

/**
 * 설비작업현황 serviceimpl
 * @author kim21017
 * @version $Id: WorkRptPtcostListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workRptPtcostListServiceTarget"
 * @spring.txbn id="workRptPtcostListService"
 * @spring.property name="workRptPtcostListDAO" ref="workRptPtcostListDAO"
 */
public class WorkRptPtcostListServiceImpl implements WorkRptPtcostListService
{
    private WorkRptPtcostListDAO workRptPtcostListDAO = null;

    public WorkRptPtcostListDAO getWorkRptPtcostListDAO() {
		return workRptPtcostListDAO;
	}

	public void setWorkRptPtcostListDAO(WorkRptPtcostListDAO workRptPtcostListDAO) {
		this.workRptPtcostListDAO = workRptPtcostListDAO;
	}

	public List findWoList(WorkRptPtcostListDTO workRptPtcostListDTO)
    {      
        return workRptPtcostListDAO.findWoList(workRptPtcostListDTO);
    }
	
	public List findPmList(WorkRptPtcostListDTO workRptPtcostListDTO)
    {      
        return workRptPtcostListDAO.findPmList(workRptPtcostListDTO);
    }
	
	public List findPtList(WorkRptPtcostListDTO workRptPtcostListDTO)
    {      
        return workRptPtcostListDAO.findPtList(workRptPtcostListDTO);
    }
	public List findUsePtList(WorkRptPtcostListDTO workRptPtcostListDTO)
    {      
        return workRptPtcostListDAO.findUsePtList(workRptPtcostListDTO);
    }
}