package dream.work.cal.pmrinsperiod.service.spring;

import common.bean.User;
import dream.work.cal.pmrinsperiod.dao.WorkCalPmRInsPeriodDetailDAO;
import dream.work.cal.pmrinsperiod.dto.WorkCalPmRInsPeriodDetailDTO;
import dream.work.cal.pmrinsperiod.service.WorkCalPmRInsPeriodDetailService;

/**
 * 예방작업일정(기간) - 상세 serviceimpl
 * @author  kim21017
 * @version $Id: WorkCalPmRInsPeriodDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmRInsPeriodDetailServiceTarget"
 * @spring.txbn id="workCalPmRInsPeriodDetailService"
 * @spring.property name="workCalPmRInsPeriodDetailDAO" ref="workCalPmRInsPeriodDetailDAO"
 */
public class WorkCalPmRInsPeriodDetailServiceImpl implements WorkCalPmRInsPeriodDetailService
{
    private WorkCalPmRInsPeriodDetailDAO workCalPmRInsPeriodDetailDAO = null;

    

	public WorkCalPmRInsPeriodDetailDAO getWorkCalPmRInsPeriodDetailDAO() {
		return workCalPmRInsPeriodDetailDAO;
	}

	public void setWorkCalPmRInsPeriodDetailDAO(
			WorkCalPmRInsPeriodDetailDAO workCalPmRInsPeriodDetailDAO) {
		this.workCalPmRInsPeriodDetailDAO = workCalPmRInsPeriodDetailDAO;
	}

	public WorkCalPmRInsPeriodDetailDTO findDetail(String pmSchedId, User user)throws Exception
    {
        return workCalPmRInsPeriodDetailDAO.findDetail(pmSchedId, user);
    }

	public int updateDetail(WorkCalPmRInsPeriodDetailDTO workCalPmRInsPeriodDetailDTO) throws Exception
    {
        return workCalPmRInsPeriodDetailDAO.updateDetail(workCalPmRInsPeriodDetailDTO);
    }
	public int inputDetail(WorkCalPmRInsPeriodDetailDTO workCalPmRInsPeriodDetailDTO) throws Exception
    {
        return workCalPmRInsPeriodDetailDAO.inputDetail(workCalPmRInsPeriodDetailDTO);
    }
}
