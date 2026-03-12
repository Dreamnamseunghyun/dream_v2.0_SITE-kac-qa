package dream.work.cal.pmrinsyear.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import dream.work.cal.pmrinsmonth.dao.WorkCalPmRInsMonthListDAO;
import dream.work.cal.pmrinsyear.dao.WorkCalPmRInsYearListDAO;
import dream.work.cal.pmrinsyear.dto.WorkCalPmRInsYearCommonDTO;
import dream.work.cal.pmrinsyear.service.WorkCalPmRInsYearListService;

/**
 * 연간작업일정 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkCalPmRInsListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 *
 * @spring.bean id="workCalPmRInsYearListServiceTarget"
 * @spring.txbn id="workCalPmRInsYearListService"
 * @spring.property name="workCalPmRInsYearListDAO" ref="workCalPmRInsYearListDAO"
 * @spring.property name="workCalPmRInsMonthListDAO" ref="workCalPmRInsMonthListDAO"
 */
public class WorkCalPmRInsYearListServiceImpl implements WorkCalPmRInsYearListService
{
    private WorkCalPmRInsYearListDAO workCalPmRInsYearListDAO = null;
    private WorkCalPmRInsMonthListDAO workCalPmRInsMonthListDAO = null;

	public WorkCalPmRInsMonthListDAO getWorkCalPmRInsMonthListDAO() {
		return workCalPmRInsMonthListDAO;
	}
	public void setWorkCalPmRInsMonthListDAO(WorkCalPmRInsMonthListDAO workCalPmRInsMonthListDAO) {
		this.workCalPmRInsMonthListDAO = workCalPmRInsMonthListDAO;
	}
	public WorkCalPmRInsYearListDAO getWorkCalPmRInsYearListDAO() {
		return workCalPmRInsYearListDAO;
	}
	public void setWorkCalPmRInsYearListDAO(WorkCalPmRInsYearListDAO workCalPmRInsYearListDAO) {
		this.workCalPmRInsYearListDAO = workCalPmRInsYearListDAO;
	}
	
	public List findSchedMonthlyList(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {
        return workCalPmRInsYearListDAO.findSchedMonthlyList(workCalPmRInsYearCommonDTO,user);
    }
	public List findSchedMonthlyFlyinsList(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {
        return workCalPmRInsYearListDAO.findSchedMonthlyFlyinsList(workCalPmRInsYearCommonDTO,user);
    }
	public List findSchedMonthlyRadioinsList(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {
        return workCalPmRInsYearListDAO.findSchedMonthlyRadioinsList(workCalPmRInsYearCommonDTO,user);
    }
	
	
	public int deleteSched(String[] deleteRows,User user) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workCalPmRInsYearListDAO.deleteSched(id,user);
            }
        return result;
    }
	
	public void confirmSched(List<Map> resultList,User user) throws Exception
	{
		String id="";
        if(!resultList.equals(null))
            for(Map map : resultList)
            {
            	id = String.valueOf(map.get("pmInsSchedId"));
            	//System.out.println("!!!!"+id);
                workCalPmRInsMonthListDAO.SP_PM_MAKE_TO_PMI(id, user);
            }
    }

    public void updateSchedule(List gridList, User user)
    {
        for(Object obj : gridList)
        {
            Map rowMap = (Map)obj;
            String scheDate     = (String)rowMap.get("SCHEDDATE");
            String wkorDate     = (String)rowMap.get("WKORDATE");
            String pmSchedId    = (String)rowMap.get("PMINSSCHEDID");
            String pmStatusCode    = (String)rowMap.get("PMSTATUSCODE");

            if("S".equals(pmStatusCode))
            {
            	if(wkorDate == "") continue;

                if(wkorDate.indexOf("-") != -1)wkorDate = CommonUtil.convertDate(wkorDate);

                workCalPmRInsYearListDAO.updateWkorDetail(pmSchedId, wkorDate, user);
            }
            else if("P".equals(pmStatusCode))
            {
            	if(scheDate == "") continue;

                if(scheDate.indexOf("-") != -1)scheDate = CommonUtil.convertDate(scheDate);

                workCalPmRInsYearListDAO.updatePlanDetail(pmSchedId, scheDate, user);

            }
        }

    }

    public String findTotalCount(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {
        return workCalPmRInsYearListDAO.findTotalCount(workCalPmRInsYearCommonDTO,user);
    }

	public List findTotalCountByMonthly(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user) {
		return workCalPmRInsYearListDAO.findTotalCountByMonthly(workCalPmRInsYearCommonDTO,user);
	}
	
	@Override
	public List findYearlyList(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO, User user) 
	{
		return workCalPmRInsYearListDAO.findYearlyList(workCalPmRInsYearCommonDTO,user);
	}
}

