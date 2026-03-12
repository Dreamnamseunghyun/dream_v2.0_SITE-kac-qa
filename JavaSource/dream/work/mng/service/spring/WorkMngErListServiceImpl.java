package dream.work.mng.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.mng.dao.WorkMngErListDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErListDTO;
import dream.work.mng.service.WorkMngErListService;

/**
 * 지적사항 목록
 * @author kim21017
 * @version $Id: WorkMngErListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngErListServiceTarget"
 * @spring.txbn id="workMngErListService"
 * @spring.property name="workMngErListDAO" ref="workMngErListDAO"
 */
public class WorkMngErListServiceImpl implements WorkMngErListService
{
    private WorkMngErListDAO workMngErListDAO = null;


	public List findList(WorkMngCommonDTO workMngCommonDTO, WorkMngErListDTO workMngErListDTO, User loginUser)
    {      
        return workMngErListDAO.findList(workMngCommonDTO, workMngErListDTO, loginUser);
    }

	public WorkMngErListDAO getWorkMngErListDAO() {
		return workMngErListDAO;
	}

	public void setWorkMngErListDAO(WorkMngErListDAO workMngErListDAO) {
		this.workMngErListDAO = workMngErListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workMngErListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

