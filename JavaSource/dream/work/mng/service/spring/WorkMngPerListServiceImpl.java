package dream.work.mng.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.mng.dao.WorkMngPerListDAO;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngPerListDTO;
import dream.work.mng.service.WorkMngPerListService;

/**
 * 성능검사 목록
 * @author kim21017
 * @version $Id: WorkMngPerListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngPerListServiceTarget"
 * @spring.txbn id="workMngPerListService"
 * @spring.property name="workMngPerListDAO" ref="workMngPerListDAO"
 */
public class WorkMngPerListServiceImpl implements WorkMngPerListService
{
    private WorkMngPerListDAO workMngPerListDAO = null;


	public List findList(WorkMngFieldDetailDTO workMngFieldDetailDTO, WorkMngPerListDTO workMngPerListDTO, User loginUser)
    {      
        return workMngPerListDAO.findList(workMngFieldDetailDTO, workMngPerListDTO, loginUser);
    }

	public WorkMngPerListDAO getWorkMngPerListDAO() {
		return workMngPerListDAO;
	}

	public void setWorkMngPerListDAO(WorkMngPerListDAO workMngPerListDAO) {
		this.workMngPerListDAO = workMngPerListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workMngPerListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

