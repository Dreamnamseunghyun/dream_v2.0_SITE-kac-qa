package dream.work.pm.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pm.list.dao.WorkPmiDInsPointListDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.service.WorkPmiDInsPointListService;

/**
 * WorkPmiDInsPoint Page - List Service implements
 * @author youngjoo38
 * @version $Id: WorkPmiDInsPointListServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmiDInsPointListServiceTarget"
 * @spring.txbn id="workPmiDInsPointListService"
 * @spring.property name="workPmiDInsPointListDAO" ref="workPmiDInsPointListDAO"
 */
public class WorkPmiDInsPointListServiceImpl implements WorkPmiDInsPointListService
{
    private WorkPmiDInsPointListDAO workPmiDInsPointListDAO = null;

    public List findList(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception
    {      
        return workPmiDInsPointListDAO.findList(workPmiDInsCommonDTO, user);
    }

    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workPmiDInsPointListDAO.deleteList(id, user);
            }
        return result;
    }

    public WorkPmiDInsPointListDAO getWorkPmiDInsPointListDAO() {
        return workPmiDInsPointListDAO;
    }

    public void setWorkPmiDInsPointListDAO(WorkPmiDInsPointListDAO workPmiDInsPointListDAO) {
        this.workPmiDInsPointListDAO = workPmiDInsPointListDAO;
    }    
    
    public String findTotalCount(WorkPmiDInsCommonDTO workPmiDInsCommonDTO,User user)  throws Exception
    {
        return workPmiDInsPointListDAO.findTotalCount(workPmiDInsCommonDTO, user);
    }
}
