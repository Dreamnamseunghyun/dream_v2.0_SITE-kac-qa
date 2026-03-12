package dream.work.mng.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.mng.dao.WorkMngFieldListDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;
import dream.work.mng.service.WorkMngFieldListService;

/**
 * 현장 목록
 * @author kim21017
 * @version $Id: WorkMngFieldListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngFieldListServiceTarget"
 * @spring.txbn id="workMngFieldListService"
 * @spring.property name="workMngFieldListDAO" ref="workMngFieldListDAO"
 */
public class WorkMngFieldListServiceImpl implements WorkMngFieldListService
{
    private WorkMngFieldListDAO workMngFieldListDAO = null;


	public List findList(WorkMngCommonDTO workMngCommonDTO, WorkMngFieldListDTO workMngFieldListDTO, User loginUser)
    {      
        return workMngFieldListDAO.findList(workMngCommonDTO, workMngFieldListDTO, loginUser);
    }

	public WorkMngFieldListDAO getWorkMngFieldListDAO() {
		return workMngFieldListDAO;
	}

	public void setWorkMngFieldListDAO(WorkMngFieldListDAO workMngFieldListDAO) {
		this.workMngFieldListDAO = workMngFieldListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workMngFieldListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

