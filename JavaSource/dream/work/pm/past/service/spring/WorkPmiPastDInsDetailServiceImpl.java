package dream.work.pm.past.service.spring;

import common.bean.User;
import dream.work.pm.past.dao.WorkPmiPastDInsDetailDAO;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsDetailDTO;
import dream.work.pm.past.service.WorkPmiPastDInsDetailService;

/**
 * WorkPmiPastDIns Page - Detail Service implements
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsDetailServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmiPastDInsDetailServiceTarget"
 * @spring.txbn id="workPmiPastDInsDetailService"
 * @spring.property name="workPmiPastDInsDetailDAO" ref="workPmiPastDInsDetailDAO"
 */
public class WorkPmiPastDInsDetailServiceImpl implements WorkPmiPastDInsDetailService
{
    private WorkPmiPastDInsDetailDAO workPmiPastDInsDetailDAO = null;
    
    public WorkPmiPastDInsDetailDAO getWorkPmiPastDInsDetailDAO()
    {
        return workPmiPastDInsDetailDAO;
    }

    public void setWorkPmiPastDInsDetailDAO(
            WorkPmiPastDInsDetailDAO workPmiPastDInsDetailDAO)
    {
        this.workPmiPastDInsDetailDAO = workPmiPastDInsDetailDAO;
    }

    public WorkPmiPastDInsDetailDTO findDetail(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception
    {   
        return workPmiPastDInsDetailDAO.findDetail(workPmiPastDInsCommonDTO, user);
    }
}
