package dream.work.cal.pmdinsmonth.service.spring;

import common.bean.User;

import dream.work.cal.pmdinsmonth.dao.WorkCalPmDInsMonthDetailDAO;
import dream.work.cal.pmdinsmonth.dto.WorkCalPmDInsMonthDetailDTO;
import dream.work.cal.pmdinsmonth.service.WorkCalPmDInsMonthDetailService;

/**
 * 월간예방일정 - 상세 serviceimpl
 * @author  kim21017
 * @version $Id: WorkCalPmDInsMonthDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmDInsMonthDetailServiceTarget"
 * @spring.txbn id="workCalPmDInsMonthDetailService"
 * @spring.property name="workCalPmDInsMonthDetailDAO" ref="workCalPmDInsMonthDetailDAO"
 */
public class WorkCalPmDInsMonthDetailServiceImpl implements WorkCalPmDInsMonthDetailService
{
    private WorkCalPmDInsMonthDetailDAO workCalPmDInsMonthDetailDAO = null;



	public WorkCalPmDInsMonthDetailDAO getWorkCalPmDInsMonthDetailDAO() {
		return workCalPmDInsMonthDetailDAO;
	}

	public void setWorkCalPmDInsMonthDetailDAO(
			WorkCalPmDInsMonthDetailDAO workCalPmDInsMonthDetailDAO) {
		this.workCalPmDInsMonthDetailDAO = workCalPmDInsMonthDetailDAO;
	}

	public WorkCalPmDInsMonthDetailDTO findDetail(String pmInsDSchedId, User user)throws Exception
    {
        return workCalPmDInsMonthDetailDAO.findDetail(pmInsDSchedId, user);
    }

	public int updateDetail(WorkCalPmDInsMonthDetailDTO workCalPmDInsMonthDetailDTO) throws Exception
    {
        return workCalPmDInsMonthDetailDAO.updateDetail(workCalPmDInsMonthDetailDTO);
    }
}
