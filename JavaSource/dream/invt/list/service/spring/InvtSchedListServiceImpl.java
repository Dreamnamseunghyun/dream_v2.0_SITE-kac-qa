package dream.invt.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.invt.list.dao.InvtSchedListDAO;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.service.InvtSchedListService;


/**
 * 감독관 목록
 * @author kim21017
 * @version $Id: InvtSchedListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="invtSchedListServiceTarget"
 * @spring.txbn id="invtSchedListService"
 * @spring.property name="invtSchedListDAO" ref="invtSchedListDAO"
 */
public class InvtSchedListServiceImpl implements InvtSchedListService
{
    private InvtSchedListDAO invtSchedListDAO = null;


	public List findList(InvtCommonDTO invtCommonDTO, InvtSchedListDTO invtSchedListDTO, User loginUser)
    {      
        return invtSchedListDAO.findList(invtCommonDTO, invtSchedListDTO, loginUser);
    }

	public InvtSchedListDAO getInvtSchedListDAO() {
		return invtSchedListDAO;
	}

	public void setInvtSchedListDAO(InvtSchedListDAO invtSchedListDAO) {
		this.invtSchedListDAO = invtSchedListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + invtSchedListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

