package enhance.kac.fins.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.fins.dao.WorkFinsListDAO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.service.WorkFinsListService;

/**
 * 비행검사 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkFinsListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workFinsListServiceTarget"
 * @spring.txbn id="workFinsListService"
 * @spring.property name="workFinsListDAO" ref="workFinsListDAO"
 */
public class WorkFinsListServiceImpl implements WorkFinsListService
{
    private WorkFinsListDAO workFinsListDAO = null;

    public WorkFinsListDAO getWorkFinsListDAO() {
		return workFinsListDAO;
	}

	public void setWorkFinsListDAO(WorkFinsListDAO workFinsListDAO) {
		this.workFinsListDAO = workFinsListDAO;
	}

	public List findBuyList(WorkFinsCommonDTO workFinsCommonDTO, User user)
    {      
        return workFinsListDAO.findBuyList(workFinsCommonDTO,user);
    }
	public String findTotalCount(WorkFinsCommonDTO workFinsCommonDTO, User user)
    {
        return workFinsListDAO.findTotalCount(workFinsCommonDTO, user);
    }
	public int deleteBuy(String[] deleteRows, User user) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workFinsListDAO.deleteBuy(id,user);
            }
        
        return result;
    }
}

