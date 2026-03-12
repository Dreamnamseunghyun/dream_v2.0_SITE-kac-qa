package dream.work.mng.er.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.mng.er.dao.WorkMngErMngDAO;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;
import dream.work.mng.er.service.WorkMngErMngService;

/**
 * WorkMngErMng Page - List Service implements
 * @author hyosung
 * @version $Id: WorkMngErMngServiceImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @spring.bean id="workMngErMngServiceTarget"
 * @spring.txbn id="workMngErMngService"
 * @spring.property name="workMngErMngDAO" ref="workMngErMngDAO"
 */
public class WorkMngErMngServiceImpl implements WorkMngErMngService
{
	private WorkMngErMngDAO workMngErMngDAO = null;

	public List findWorkMngErMng(WorkMngErMngCommonDTO workMngErMngCommonDTO, User user) throws Exception
    {      
        return workMngErMngDAO.findWorkMngErMng(workMngErMngCommonDTO,user);
    }


	public WorkMngErMngDAO getWorkMngErMngDAO() {
		return workMngErMngDAO;
	}

	public void setWorkMngErMngDAO(WorkMngErMngDAO workMngErMngDAO) {
		this.workMngErMngDAO = workMngErMngDAO;
	}
	public String findTotalCount(WorkMngErMngCommonDTO workMngErMngCommonDTO,User user) throws Exception
    {
        return workMngErMngDAO.findTotalCount(workMngErMngCommonDTO, user);
    }
}

