package dream.work.mng.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.mng.dao.WorkMngBestListDAO;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.service.WorkMngBestListService;

/**
 * 수범사례 목록
 * @author kim21017
 * @version $Id: WorkMngBestListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngBestListServiceTarget"
 * @spring.txbn id="workMngBestListService"
 * @spring.property name="workMngBestListDAO" ref="workMngBestListDAO"
 */
public class WorkMngBestListServiceImpl implements WorkMngBestListService
{
    private WorkMngBestListDAO workMngBestListDAO = null;


	public List findList(WorkMngCommonDTO workMngCommonDTO, WorkMngBestListDTO workMngBestListDTO, User loginUser)
    {      
        return workMngBestListDAO.findList(workMngCommonDTO, workMngBestListDTO, loginUser);
    }

	public WorkMngBestListDAO getWorkMngBestListDAO() {
		return workMngBestListDAO;
	}

	public void setWorkMngBestListDAO(WorkMngBestListDAO workMngBestListDAO) {
		this.workMngBestListDAO = workMngBestListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workMngBestListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

