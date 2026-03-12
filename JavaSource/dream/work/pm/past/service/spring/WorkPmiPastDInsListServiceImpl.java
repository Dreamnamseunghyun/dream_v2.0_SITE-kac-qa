package dream.work.pm.past.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pm.past.dao.WorkPmiPastDInsListDAO;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.service.WorkPmiPastDInsListService;

/**
 * WorkPmiPastDIns Page - List Service implements
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsListServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmiPastDInsListServiceTarget"
 * @spring.txbn id="workPmiPastDInsListService"
 * @spring.property name="workPmiPastDInsListDAO" ref="workPmiPastDInsListDAO"
 */
public class WorkPmiPastDInsListServiceImpl implements WorkPmiPastDInsListService
{
    private WorkPmiPastDInsListDAO workPmiPastDInsListDAO = null;

    public List findList(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception
    {      
        return workPmiPastDInsListDAO.findList(workPmiPastDInsCommonDTO,user);
    }

    public WorkPmiPastDInsListDAO getWorkPmiPastDInsListDAO() {
        return workPmiPastDInsListDAO;
    }

    public void setWorkPmiPastDInsListDAO(WorkPmiPastDInsListDAO workPmiPastDInsListDAO) {
        this.workPmiPastDInsListDAO = workPmiPastDInsListDAO;
    }    
    
    public String findTotalCount(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO,User user)  throws Exception
    {
        return workPmiPastDInsListDAO.findTotalCount(workPmiPastDInsCommonDTO, user);
    }
}
