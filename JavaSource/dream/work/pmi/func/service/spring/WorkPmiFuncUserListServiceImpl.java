package dream.work.pmi.func.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pmi.func.dao.WorkPmiFuncUserListDAO;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
import dream.work.pmi.func.service.WorkPmiFuncUserListService;

/**
 * WorkPmiFuncUser Page - List Service implements
 * @author hyosung
 * @version $Id: WorkPmiFuncUserListServiceImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @spring.bean id="workPmiFuncUserListServiceTarget"
 * @spring.txbn id="workPmiFuncUserListService"
 * @spring.property name="workPmiFuncUserListDAO" ref="workPmiFuncUserListDAO"
 */
public class WorkPmiFuncUserListServiceImpl implements WorkPmiFuncUserListService
{
	private WorkPmiFuncUserListDAO workPmiFuncUserListDAO = null;

	public List findWorkPmiFuncUserList(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception
    {      
        return workPmiFuncUserListDAO.findWorkPmiFuncUserList(workPmiFuncUserCommonDTO,user);
    }

	public int deleteWorkPmiFuncUserList( String[] deleteRows, User user) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workPmiFuncUserListDAO.deleteWorkPmiFuncUserList(id, user);
            }
        return result;
    }

	public WorkPmiFuncUserListDAO getWorkPmiFuncUserListDAO() {
		return workPmiFuncUserListDAO;
	}

	public void setWorkPmiFuncUserListDAO(WorkPmiFuncUserListDAO workPmiFuncUserListDAO) {
		this.workPmiFuncUserListDAO = workPmiFuncUserListDAO;
	}
	public String findTotalCount(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO,User user) throws Exception
    {
        return workPmiFuncUserListDAO.findTotalCount(workPmiFuncUserCommonDTO, user);
    }
}

