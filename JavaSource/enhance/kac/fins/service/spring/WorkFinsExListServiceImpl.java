package enhance.kac.fins.service.spring;

import java.util.List;

import common.bean.User;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;
import enhance.kac.fins.dao.WorkFinsExListDAO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;
import enhance.kac.fins.service.WorkFinsExListService;

/**
 * 비행검사item 목록 serviceimpl
 * @author kim21017
 * @version $Id: WorkFinsExListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workFinsExListServiceTarget"
 * @spring.txbn id="workFinsExListService"
 * @spring.property name="workFinsExListDAO" ref="workFinsExListDAO"
 */
public class WorkFinsExListServiceImpl implements WorkFinsExListService
{
    private WorkFinsExListDAO workFinsExListDAO = null;

    public WorkFinsExListDAO getWorkFinsExListDAO() {
		return workFinsExListDAO;
	}
	public void setWorkFinsExListDAO(WorkFinsExListDAO workFinsExListDAO) {
		this.workFinsExListDAO = workFinsExListDAO;
	}
	
	public List findItemList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsExListDTO workFinsExListDTO,User user)
    {      
        return workFinsExListDAO.findItemList(workFinsCommonDTO, workFinsExListDTO, user);
    }
	
	public int deleteItemList(String[] deleteRows , String[] deleteRowsExt) throws Exception{
        int result = 0;
        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + workFinsExListDAO.deleteItemList(deleteRows[i], deleteRowsExt[i] );
        }
        
        return result;
    }
}

