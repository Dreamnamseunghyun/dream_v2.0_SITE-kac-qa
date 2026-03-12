package dream.work.mng.field.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.mng.field.dao.WorkMngFieldMngDAO;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;
import dream.work.mng.field.service.WorkMngFieldMngService;

/**
 * WorkMng Page - List Service implements
 * @author hyosung
 * @version $Id: WorkMngFieldMngServiceImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @spring.bean id="workMngFieldMngServiceTarget"
 * @spring.txbn id="workMngFieldMngService"
 * @spring.property name="workMngFieldMngDAO" ref="workMngFieldMngDAO"
 */
public class WorkMngFieldMngServiceImpl implements WorkMngFieldMngService
{
	private WorkMngFieldMngDAO workMngFieldMngDAO = null;

	public List findWorkMngFieldMng(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception
    {      
        return workMngFieldMngDAO.findWorkMngFieldMng(workMngFieldMngCommonDTO,user);
    }


	public WorkMngFieldMngDAO getWorkMngFieldMngDAO() {
		return workMngFieldMngDAO;
	}

	public void setWorkMngFieldMngDAO(WorkMngFieldMngDAO workMngFieldMngDAO) {
		this.workMngFieldMngDAO = workMngFieldMngDAO;
	}
	public String findTotalCount(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO,User user) throws Exception
    {
        return workMngFieldMngDAO.findTotalCount(workMngFieldMngCommonDTO, user);
    }
}

