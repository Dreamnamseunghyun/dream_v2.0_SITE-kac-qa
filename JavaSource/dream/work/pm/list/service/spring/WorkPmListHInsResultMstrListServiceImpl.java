package dream.work.pm.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pm.list.dao.WorkPmListHInsResultMstrListDAO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;
import dream.work.pm.list.service.WorkPmListHInsResultMstrListService;

/**
 * WorkPmListHInsResultMstr Page - List Service implements
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrListServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmListHInsResultMstrListServiceTarget"
 * @spring.txbn id="workPmListHInsResultMstrListService"
 * @spring.property name="workPmListHInsResultMstrListDAO" ref="workPmListHInsResultMstrListDAO"
 */
public class WorkPmListHInsResultMstrListServiceImpl implements WorkPmListHInsResultMstrListService
{
    private WorkPmListHInsResultMstrListDAO workPmListHInsResultMstrListDAO = null;

    public List findList(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user) throws Exception
    {      
        return workPmListHInsResultMstrListDAO.findList(workPmListHInsResultMstrCommonDTO,user);
    }

    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workPmListHInsResultMstrListDAO.deleteList(id, user);
            }
        return result;
    }

    public WorkPmListHInsResultMstrListDAO getWorkPmListHInsResultMstrListDAO() {
        return workPmListHInsResultMstrListDAO;
    }

    public void setWorkPmListHInsResultMstrListDAO(WorkPmListHInsResultMstrListDAO workPmListHInsResultMstrListDAO) {
        this.workPmListHInsResultMstrListDAO = workPmListHInsResultMstrListDAO;
    }    
    
    public String findTotalCount(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO,User user)  throws Exception
    {
        return workPmListHInsResultMstrListDAO.findTotalCount(workPmListHInsResultMstrCommonDTO, user);
    }
}
