package dream.work.cal.pmrinsmonth.service.spring;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import dream.work.cal.pmrinsmonth.dao.WorkCalPmRInsMonthListDAO;
import dream.work.cal.pmrinsmonth.dto.WorkCalPmRInsMonthCommonDTO;
import dream.work.cal.pmrinsmonth.service.WorkCalPmRInsMonthListService;

/**
 * 월간예방일정 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkCalPmRInsMonthListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 *
 * @spring.bean id="workCalPmRInsMonthListServiceTarget"
 * @spring.txbn id="workCalPmRInsMonthListService"
 * @spring.property name="workCalPmRInsMonthListDAO" ref="workCalPmRInsMonthListDAO"
 */
public class WorkCalPmRInsMonthListServiceImpl implements WorkCalPmRInsMonthListService
{
    private WorkCalPmRInsMonthListDAO workCalPmRInsMonthListDAO = null;


	public WorkCalPmRInsMonthListDAO getWorkCalPmRInsMonthListDAO() {
		return workCalPmRInsMonthListDAO;
	}
	public void setWorkCalPmRInsMonthListDAO(
			WorkCalPmRInsMonthListDAO workCalPmRInsMonthListDAO) {
		this.workCalPmRInsMonthListDAO = workCalPmRInsMonthListDAO;
	}
	
	public List findSchedList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {
        return workCalPmRInsMonthListDAO.findSchedList(workCalPmRInsMonthCommonDTO,user);
    }
	public List findSchedFlyinsList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {
        return workCalPmRInsMonthListDAO.findSchedFlyinsList(workCalPmRInsMonthCommonDTO,user);
    }
	public List findSchedRadioinsList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {
        return workCalPmRInsMonthListDAO.findSchedRadioinsList(workCalPmRInsMonthCommonDTO,user);
    }
	
	public String findTotalCount(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {
        return workCalPmRInsMonthListDAO.findTotalCount(workCalPmRInsMonthCommonDTO, user);
    }
	
	public String[][] findSchedule(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user) throws IOException{

		return workCalPmRInsMonthListDAO.findSchedule(workCalPmRInsMonthCommonDTO, user);
	}

	public int deleteSched(String[] deleteRows, User user) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workCalPmRInsMonthListDAO.deleteSched(id, user);
            }
        return result;
    }

	public void monthlyScheduled(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO,User user) throws Exception{


		String[] nextSchedList = workCalPmRInsMonthListDAO.nextSchedList(workCalPmRInsMonthCommonDTO, user);

		if(nextSchedList!=null&&nextSchedList.length>0){
			for(String id:nextSchedList){
				workCalPmRInsMonthListDAO.SP_PM_MAKE_TO_PMI(id, user);
			}
		}
    }

	public void dailyScheduled(String[] fixRows, WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO,User user) throws Exception{


        if(!fixRows.equals(null))
            for(String id : fixRows)
            {
                workCalPmRInsMonthListDAO.SP_PM_MAKE_TO_PMI(id, user);
            }
    }


    public void updateSchedule(List gridList, User user)
    {
        for(Object obj : gridList)
        {
            Map rowMap = (Map)obj;
            String scheDate     = ((String)rowMap.get("SCHEDDATE"));
            String pmInsSchedId    = (String)rowMap.get("PMINSSCHEDID");

            if(scheDate == "") continue;
            
            if(scheDate.indexOf("-") != -1)scheDate = CommonUtil.convertDate(scheDate);

            workCalPmRInsMonthListDAO.updateScheduleDate(pmInsSchedId, scheDate, user);
        }

    }

}

