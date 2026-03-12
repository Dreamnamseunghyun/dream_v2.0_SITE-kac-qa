package dream.work.cal.pmrinsyear.service.spring;

import common.bean.User;
import dream.work.cal.pmrinsyear.dao.WorkCalPmRInsChangeSchedDAO;
import dream.work.cal.pmrinsyear.dto.WorkCalPmRInsChangeSchedDTO;
import dream.work.cal.pmrinsyear.form.WorkCalPmRInsChangeSchedForm;
import dream.work.cal.pmrinsyear.service.WorkCalPmRInsChangeSchedService;

/**
 * 점검일정 변경 serviceimpl
 * @author kim21017
 * @version $Id: WorkCalPmRInsChangeSchedServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 *
 * @spring.bean id="workCalPmRInsChangeSchedServiceTarget"
 * @spring.txbn id="workCalPmRInsChangeSchedService"
 * @spring.property name="workCalPmRInsChangeSchedDAO" ref="workCalPmRInsChangeSchedDAO"
 */
public class WorkCalPmRInsChangeSchedServiceImpl implements WorkCalPmRInsChangeSchedService
{
    private WorkCalPmRInsChangeSchedDAO workCalPmRInsChangeSchedDAO = null;

    public WorkCalPmRInsChangeSchedDAO getWorkCalPmRInsChangeSchedDAO() {
		return workCalPmRInsChangeSchedDAO;
	}
	public void setWorkCalPmRInsChangeSchedDAO(WorkCalPmRInsChangeSchedDAO workCalPmRInsChangeSchedDAO) {
		this.workCalPmRInsChangeSchedDAO = workCalPmRInsChangeSchedDAO;
	}
	
	public int changeSched(WorkCalPmRInsChangeSchedForm workCalPmRInsChangeSchedForm, User user) throws Exception{
        int result = 0;
        WorkCalPmRInsChangeSchedDTO workCalPmRInsChangeSchedDTO = workCalPmRInsChangeSchedForm.getWorkCalPmRInsChangeSchedDTO();
        
        String[] pmInsSchedIdArr = workCalPmRInsChangeSchedDTO.getPmInsSchedId().split("\\^");
        
        if(!pmInsSchedIdArr.equals(null)) 
        {
            for(String pmInsSchedId:pmInsSchedIdArr)
            {
            	String pmSchedStatus = workCalPmRInsChangeSchedDAO.findStatus(pmInsSchedId, user);
            	
            	if("S".equals(pmSchedStatus))
            	{
            		workCalPmRInsChangeSchedDAO.changeSched(workCalPmRInsChangeSchedDTO.getChangeDate(), pmInsSchedId, user);
            		result += workCalPmRInsChangeSchedDAO.changeWkorSched(workCalPmRInsChangeSchedDTO.getChangeDate(), pmInsSchedId, user);
            	}
            	else if("P".equals(pmSchedStatus))
            	{
            		result += workCalPmRInsChangeSchedDAO.changeSched(workCalPmRInsChangeSchedDTO.getChangeDate(), pmInsSchedId, user);
            	}
           	}
        }
        
        return result;
    }
}

