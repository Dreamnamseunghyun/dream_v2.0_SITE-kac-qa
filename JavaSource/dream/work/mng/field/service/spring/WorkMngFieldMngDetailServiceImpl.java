package dream.work.mng.field.service.spring;

import common.bean.User;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.field.dao.WorkMngFieldMngDetailDAO;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;
import dream.work.mng.field.service.WorkMngFieldMngDetailService;

/**
 * WorkMng Page - Detail Service implements
 * @author hyosung
 * @version $Id: WorkMngFieldMngDetailServiceImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @spring.bean id="workMngFieldMngDetailServiceTarget"
 * @spring.txbn id="workMngFieldMngDetailService"
 * @spring.property name="workMngFieldMngDetailDAO" ref="workMngFieldMngDetailDAO"
 */
public class WorkMngFieldMngDetailServiceImpl implements WorkMngFieldMngDetailService
{
    private WorkMngFieldMngDetailDAO workMngFieldMngDetailDAO = null;
    
    public WorkMngFieldDetailDTO findWorkMngFieldMngDetail(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception
    {
    	return workMngFieldMngDetailDAO.findWorkMngFieldMngDetail(workMngFieldMngCommonDTO, user);
    }
    public int updateWorkMngFieldMngDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO, User user) throws Exception
    {
    	 return workMngFieldMngDetailDAO.updateWorkMngFieldMngDetail(workMngFieldDetailDTO, user);
    }

	public WorkMngFieldMngDetailDAO getWorkMngFieldMngDetailDAO() {
		return workMngFieldMngDetailDAO;
	}

	public void setWorkMngFieldMngDetailDAO(WorkMngFieldMngDetailDAO workMngFieldMngDetailDAO) {
		this.workMngFieldMngDetailDAO = workMngFieldMngDetailDAO;
	}
}
