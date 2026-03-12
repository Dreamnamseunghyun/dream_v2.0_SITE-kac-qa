package enhance.kac.mngins.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.mngins.dao.WorkMnginsListDAO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.service.WorkMnginsListService;

/**
 * 관리검사 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkMnginsListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMnginsListServiceTarget"
 * @spring.txbn id="workMnginsListService"
 * @spring.property name="workMnginsListDAO" ref="workMnginsListDAO"
 */
public class WorkMnginsListServiceImpl implements WorkMnginsListService
{
    private WorkMnginsListDAO workMnginsListDAO = null;

    public WorkMnginsListDAO getWorkMnginsListDAO() {
		return workMnginsListDAO;
	}

	public void setWorkMnginsListDAO(WorkMnginsListDAO workMnginsListDAO) {
		this.workMnginsListDAO = workMnginsListDAO;
	}

	public List findBuyList(WorkMnginsCommonDTO workMnginsCommonDTO, User user)
    {      
        return workMnginsListDAO.findBuyList(workMnginsCommonDTO,user);
    }
	public String findTotalCount(WorkMnginsCommonDTO workMnginsCommonDTO, User user)
    {
        return workMnginsListDAO.findTotalCount(workMnginsCommonDTO, user);
    }
	public int deleteBuy(String[] deleteRows, User user) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workMnginsListDAO.deleteBuy(id,user);
            }
        
        return result;
    }
}

