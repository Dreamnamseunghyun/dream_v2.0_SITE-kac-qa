package dream.work.cal.pmdinsmonth.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.work.cal.pmdinsmonth.dao.WorkCalPmDInsMonthListDAO;
import dream.work.cal.pmdinsmonth.dto.WorkCalPmDInsMonthCommonDTO;
import dream.work.cal.pmdinsmonth.service.WorkCalPmDInsMonthListService;
import dream.work.cal.pmrinsmonth.dto.WorkCalPmRInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkCalPmDInsMonthListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 *
 * @spring.bean id="workCalPmDInsMonthListServiceTarget"
 * @spring.txbn id="workCalPmDInsMonthListService"
 * @spring.property name="workCalPmDInsMonthListDAO" ref="workCalPmDInsMonthListDAO"
 */
public class WorkCalPmDInsMonthListServiceImpl implements WorkCalPmDInsMonthListService
{
    private WorkCalPmDInsMonthListDAO workCalPmDInsMonthListDAO = null;

	public WorkCalPmDInsMonthListDAO getWorkCalPmDInsMonthListDAO() {
		return workCalPmDInsMonthListDAO;
	}
	public void setWorkCalPmDInsMonthListDAO(
			WorkCalPmDInsMonthListDAO workCalPmDInsMonthListDAO) {
		this.workCalPmDInsMonthListDAO = workCalPmDInsMonthListDAO;
	}
	
	public List findSchedList(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user)
    {
        return workCalPmDInsMonthListDAO.findSchedList(workCalPmDInsMonthCommonDTO,user);
    }
	public String findTotalCount(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user)
    {
        return workCalPmDInsMonthListDAO.findTotalCount(workCalPmDInsMonthCommonDTO, user);
    }
	public String[][] findSchedule(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user) throws IOException{

		return workCalPmDInsMonthListDAO.findSchedule(workCalPmDInsMonthCommonDTO, user);
	}
	
	public int deleteSched(String[] deleteRows, User user) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workCalPmDInsMonthListDAO.deleteSched(id, user);
            }
        return result;
    }

	public void monthlyScheduled(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO,User user) throws Exception
	{
		String[] nextSchedList = workCalPmDInsMonthListDAO.nextSchedList(workCalPmDInsMonthCommonDTO, user);

		if(nextSchedList!=null&&nextSchedList.length>0){
			for(String id:nextSchedList){
				workCalPmDInsMonthListDAO.SP_PM_MAKE_TO_PMIDAY(id, user);
			}
		}
    }
}

