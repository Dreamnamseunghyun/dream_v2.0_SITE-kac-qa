package dream.work.pm.past.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.work.pm.past.dao.WorkCalPmPastDInsMonthListDAO;
import dream.work.pm.past.dto.WorkCalPmPastDInsMonthCommonDTO;
import dream.work.pm.past.service.WorkCalPmPastDInsMonthListService;

/**
 * 월간예방일정 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkCalPmPastDInsMonthListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 *
 * @spring.bean id="workCalPmPastDInsMonthListServiceTarget"
 * @spring.txbn id="workCalPmPastDInsMonthListService"
 * @spring.property name="workCalPmPastDInsMonthListDAO" ref="workCalPmPastDInsMonthListDAO"
 */
public class WorkCalPmPastDInsMonthListServiceImpl implements WorkCalPmPastDInsMonthListService
{
    private WorkCalPmPastDInsMonthListDAO workCalPmPastDInsMonthListDAO = null;

	public WorkCalPmPastDInsMonthListDAO getWorkCalPmPastDInsMonthListDAO() {
		return workCalPmPastDInsMonthListDAO;
	}
	public void setWorkCalPmPastDInsMonthListDAO(
			WorkCalPmPastDInsMonthListDAO workCalPmPastDInsMonthListDAO) {
		this.workCalPmPastDInsMonthListDAO = workCalPmPastDInsMonthListDAO;
	}
	
	public List findSchedList(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO, User user)
    {
        return workCalPmPastDInsMonthListDAO.findSchedList(workCalPmPastDInsMonthCommonDTO,user);
    }
	public String findTotalCount(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO, User user)
    {
        return workCalPmPastDInsMonthListDAO.findTotalCount(workCalPmPastDInsMonthCommonDTO, user);
    }
	public String[][] findSchedule(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO, User user) throws IOException{

		return workCalPmPastDInsMonthListDAO.findSchedule(workCalPmPastDInsMonthCommonDTO, user);
	}
}

