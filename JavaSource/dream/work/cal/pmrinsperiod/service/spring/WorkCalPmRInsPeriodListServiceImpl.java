package dream.work.cal.pmrinsperiod.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.cal.pmrinsmonth.dao.WorkCalPmRInsMonthListDAO;
import dream.work.cal.pmrinsperiod.dao.WorkCalPmRInsPeriodListDAO;
import dream.work.cal.pmrinsperiod.dto.WorkCalPmRInsPeriodCommonDTO;
import dream.work.cal.pmrinsperiod.service.WorkCalPmRInsPeriodListService;

/**
 * 예방작업일정(기간) - 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkCalPmRInsPeriodListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 *
 * @spring.bean id="workCalPmRInsPeriodListServiceTarget"
 * @spring.txbn id="workCalPmRInsPeriodListService"
 * @spring.property name="workCalPmRInsPeriodListDAO" ref="workCalPmRInsPeriodListDAO"
 * @spring.property name="workCalPmRInsMonthListDAO" ref="workCalPmRInsMonthListDAO"
 */
public class WorkCalPmRInsPeriodListServiceImpl implements WorkCalPmRInsPeriodListService
{
    private WorkCalPmRInsPeriodListDAO workCalPmRInsPeriodListDAO = null;
    private WorkCalPmRInsMonthListDAO workCalPmRInsMonthListDAO = null;

	public WorkCalPmRInsMonthListDAO getWorkCalPmRInsMonthListDAO() {
		return workCalPmRInsMonthListDAO;
	}
	public void setWorkCalPmRInsMonthListDAO(WorkCalPmRInsMonthListDAO workCalPmRInsMonthListDAO) {
		this.workCalPmRInsMonthListDAO = workCalPmRInsMonthListDAO;
	}
	public WorkCalPmRInsPeriodListDAO getWorkCalPmRInsPeriodListDAO() {
		return workCalPmRInsPeriodListDAO;
	}
	public void setWorkCalPmRInsPeriodListDAO(WorkCalPmRInsPeriodListDAO workCalPmRInsPeriodListDAO) {
		this.workCalPmRInsPeriodListDAO = workCalPmRInsPeriodListDAO;
	}
	
	public List findSchedList(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        return workCalPmRInsPeriodListDAO.findSchedList(workCalPmRInsPeriodCommonDTO, user);
    }
	public List findSchedFlyinsList(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        return workCalPmRInsPeriodListDAO.findSchedFlyinsList(workCalPmRInsPeriodCommonDTO, user);
    }
	public List findSchedRadioinsList(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        return workCalPmRInsPeriodListDAO.findSchedRadioinsList(workCalPmRInsPeriodCommonDTO, user);
    }
	
	public String findTotalCount(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        return workCalPmRInsPeriodListDAO.findTotalCount(workCalPmRInsPeriodCommonDTO, user);
    }

	public int deleteSched(String[] deleteRows, User user) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workCalPmRInsPeriodListDAO.deleteSched(id, user);
            }
        return result;
    }

	public int confirmSched(String[] confirmRows, User user) throws Exception{
        int result = 0;

        if(!confirmRows.equals(null))
            for(String id : confirmRows)
            {
            	 workCalPmRInsMonthListDAO.SP_PM_MAKE_TO_PMI(id, user);
            }
        return result;
    }

    public void updateSchedule(List gridList, User user)
    {
        for(Object obj : gridList)
        {
            Map rowMap = (Map)obj;
            String scheDate     = ((String)rowMap.get("SCHEDDATE")).substring(0, 10);
            String pmSchedId    = (String)rowMap.get("PMSCHEDID");

            if(scheDate == "") continue;

            workCalPmRInsPeriodListDAO.updateDetail(pmSchedId, scheDate, user);
        }

    }
}

