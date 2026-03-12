package dream.work.cal.pmptrlmonth.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.work.cal.pmptrlmonth.dao.WorkCalPmPtrlMonthListDAO;
import dream.work.cal.pmptrlmonth.dto.WorkCalPmPtrlMonthCommonDTO;
import dream.work.cal.pmptrlmonth.service.WorkCalPmPtrlMonthListService;

/**
 * 월간예방일정 - 목록 serviceimpl
 * @author youngjoo38
 * @version $Id: WorkCalPmPtrlMonthListServiceImpl.java,v 1.0 2017/09/24 09:12:51 youngjoo38 Exp $
 * @since 1.0
 *
 * @spring.bean id="workCalPmPtrlMonthListServiceTarget"
 * @spring.txbn id="workCalPmPtrlMonthListService"
 * @spring.property name="workCalPmPtrlMonthListDAO" ref="workCalPmPtrlMonthListDAO"
 */
public class WorkCalPmPtrlMonthListServiceImpl implements WorkCalPmPtrlMonthListService
{
    private WorkCalPmPtrlMonthListDAO workCalPmPtrlMonthListDAO = null;


	public WorkCalPmPtrlMonthListDAO getWorkCalPmPtrlMonthListDAO() {
		return workCalPmPtrlMonthListDAO;
	}
	public void setWorkCalPmPtrlMonthListDAO(
			WorkCalPmPtrlMonthListDAO workCalPmPtrlMonthListDAO) {
		this.workCalPmPtrlMonthListDAO = workCalPmPtrlMonthListDAO;
	}
	
	public List findSchedList(WorkCalPmPtrlMonthCommonDTO workCalPmPtrlMonthCommonDTO, User user)
    {
        return workCalPmPtrlMonthListDAO.findSchedList(workCalPmPtrlMonthCommonDTO,user);
    }
	public String[][] findSchedule(WorkCalPmPtrlMonthCommonDTO workCalPmPtrlMonthCommonDTO, User user) throws IOException{

		return workCalPmPtrlMonthListDAO.findSchedule(workCalPmPtrlMonthCommonDTO, user);
	}

	public int deleteSched(String[] deleteRows, User user) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workCalPmPtrlMonthListDAO.deleteSched(id, user);
            }
        return result;
    }

}

