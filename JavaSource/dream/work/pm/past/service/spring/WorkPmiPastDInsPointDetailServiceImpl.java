package dream.work.pm.past.service.spring;

import common.bean.User;
import dream.work.pm.past.dao.WorkPmiPastDInsPointDetailDAO;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsPointDetailDTO;
import dream.work.pm.past.service.WorkPmiPastDInsPointDetailService;

/**
 * WorkPmiPastDInsPoint Page - Detail Service implements
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsPointDetailServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmiPastDInsPointDetailServiceTarget"
 * @spring.txbn id="workPmiPastDInsPointDetailService"
 * @spring.property name="workPmiPastDInsPointDetailDAO" ref="workPmiPastDInsPointDetailDAO"
 */
public class WorkPmiPastDInsPointDetailServiceImpl implements WorkPmiPastDInsPointDetailService
{
    private WorkPmiPastDInsPointDetailDAO workPmiPastDInsPointDetailDAO = null;
    
    public WorkPmiPastDInsPointDetailDAO getWorkPmiPastDInsPointDetailDAO()
    {
        return workPmiPastDInsPointDetailDAO;
    }

    public void setWorkPmiPastDInsPointDetailDAO(
            WorkPmiPastDInsPointDetailDAO workPmiPastDInsPointDetailDAO)
    {
        this.workPmiPastDInsPointDetailDAO = workPmiPastDInsPointDetailDAO;
    }

    public WorkPmiPastDInsPointDetailDTO findDetail(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception
    {
        return workPmiPastDInsPointDetailDAO.findDetail(workPmiPastDInsCommonDTO, user);
    }
}
