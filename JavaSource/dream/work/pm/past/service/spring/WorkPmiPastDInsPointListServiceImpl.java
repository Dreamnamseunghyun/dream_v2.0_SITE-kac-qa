package dream.work.pm.past.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pm.past.dao.WorkPmiPastDInsPointListDAO;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.service.WorkPmiPastDInsPointListService;

/**
 * WorkPmiPastDInsPoint Page - List Service implements
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsPointListServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmiPastDInsPointListServiceTarget"
 * @spring.txbn id="workPmiPastDInsPointListService"
 * @spring.property name="workPmiPastDInsPointListDAO" ref="workPmiPastDInsPointListDAO"
 */
public class WorkPmiPastDInsPointListServiceImpl implements WorkPmiPastDInsPointListService
{
    private WorkPmiPastDInsPointListDAO workPmiPastDInsPointListDAO = null;

    public List findList(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception
    {      
        return workPmiPastDInsPointListDAO.findList(workPmiPastDInsCommonDTO, user);
    }

    public WorkPmiPastDInsPointListDAO getWorkPmiPastDInsPointListDAO() {
        return workPmiPastDInsPointListDAO;
    }

    public void setWorkPmiPastDInsPointListDAO(WorkPmiPastDInsPointListDAO workPmiPastDInsPointListDAO) {
        this.workPmiPastDInsPointListDAO = workPmiPastDInsPointListDAO;
    }    
    
    public String findTotalCount(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO,User user)  throws Exception
    {
        return workPmiPastDInsPointListDAO.findTotalCount(workPmiPastDInsCommonDTO, user);
    }
}
