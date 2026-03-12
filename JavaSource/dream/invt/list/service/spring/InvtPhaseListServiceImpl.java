package dream.invt.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.invt.list.dao.InvtPhaseListDAO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.service.InvtPhaseListService;




/**
 * 목록 serviceimpl
 * @author kim21017
 * @version $Id: InvtPhaseListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="invtPhaseListServiceTarget"
 * @spring.txbn id="invtPhaseListService"
 * @spring.property name="invtPhaseListDAO" ref="invtPhaseListDAO"
 */
public class InvtPhaseListServiceImpl implements InvtPhaseListService
{
    private InvtPhaseListDAO invtPhaseListDAO = null;

    public InvtPhaseListDAO getInvtPhaseListDAO() {
		return invtPhaseListDAO;
	}
	public void setInvtPhaseListDAO(InvtPhaseListDAO invtPhaseListDAO) {
		this.invtPhaseListDAO = invtPhaseListDAO;
	}
	
	public List findList(InvtCommonDTO invtCommonDTO, User user)
    {      
        return invtPhaseListDAO.findList(invtCommonDTO, user);
    }
	
	public int deleteList(String[] deleteRows) throws Exception{
        int result = 0;
        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + invtPhaseListDAO.deleteList(deleteRows[i] );
        }
        
        return result;
    }
}

