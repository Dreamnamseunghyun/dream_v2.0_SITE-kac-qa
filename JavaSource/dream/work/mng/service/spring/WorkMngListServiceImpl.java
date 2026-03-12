package dream.work.mng.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.mng.dao.WorkMngListDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.service.WorkMngListService;

/**
 * WorkMng Page - List Service implements
 * @author hyosung
 * @version $Id: WorkMngListServiceImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @spring.bean id="workMngListServiceTarget"
 * @spring.txbn id="workMngListService"
 * @spring.property name="workMngListDAO" ref="workMngListDAO"
 */
public class WorkMngListServiceImpl implements WorkMngListService
{
	private WorkMngListDAO workMngListDAO = null;

	public List findWorkMngList(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception
    {      
        return workMngListDAO.findWorkMngList(workMngCommonDTO,user);
    }

	public int deleteWorkMngList( String[] deleteRows, User user) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workMngListDAO.deleteWorkMngList(id, user);
            }
        return result;
    }

	public WorkMngListDAO getWorkMngListDAO() {
		return workMngListDAO;
	}

	public void setWorkMngListDAO(WorkMngListDAO workMngListDAO) {
		this.workMngListDAO = workMngListDAO;
	}
	public String findTotalCount(WorkMngCommonDTO workMngCommonDTO,User user) throws Exception
    {
        return workMngListDAO.findTotalCount(workMngCommonDTO, user);
    }
}

