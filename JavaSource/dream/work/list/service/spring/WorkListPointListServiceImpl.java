package dream.work.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.list.dao.WorkListPointListDAO;
import dream.work.list.dto.WorkListPointListDTO;
import dream.work.list.dto.WorkListPtrlResultCommonDTO;
import dream.work.list.service.WorkListPointListService;

/**
 * WorkListPoint Page - List Service implements
 * @author youngjoo38
 * @version $Id: WorkListPointListServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workListPointListServiceTarget"
 * @spring.txbn id="workListPointListService"
 * @spring.property name="workListPointListDAO" ref="workListPointListDAO"
 */
public class WorkListPointListServiceImpl implements WorkListPointListService
{
    private WorkListPointListDAO workListPointListDAO = null;

    public List findList(WorkListPtrlResultCommonDTO workListPtrlResultCommonDTO, WorkListPointListDTO workListPointListDTO, User user) throws Exception
    {      
        return workListPointListDAO.findList(workListPtrlResultCommonDTO,workListPointListDTO,user);
    }

    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workListPointListDAO.deleteList(id, user);
            }
        return result;
    }

    public WorkListPointListDAO getWorkListPointListDAO() {
        return workListPointListDAO;
    }

    public void setWorkListPointListDAO(WorkListPointListDAO workListPointListDAO) {
        this.workListPointListDAO = workListPointListDAO;
    }    
    
    public String findTotalCount(WorkListPtrlResultCommonDTO workListPtrlResultCommonDTO, WorkListPointListDTO workListPointListDTO, User user)  throws Exception
    {
        return workListPointListDAO.findTotalCount(workListPtrlResultCommonDTO, workListPointListDTO, user);
    }
}
