package dream.invt.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.invt.list.dao.InvtChargerListDAO;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.service.InvtChargerListService;


/**
 * 감독관 목록
 * @author kim21017
 * @version $Id: InvtChargerListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="invtChargerListServiceTarget"
 * @spring.txbn id="invtChargerListService"
 * @spring.property name="invtChargerListDAO" ref="invtChargerListDAO"
 */
public class InvtChargerListServiceImpl implements InvtChargerListService
{
    private InvtChargerListDAO invtChargerListDAO = null;


	public List findList(InvtCommonDTO invtCommonDTO, InvtChargerListDTO invtChargerListDTO, User loginUser)
    {      
        return invtChargerListDAO.findList(invtCommonDTO, invtChargerListDTO, loginUser);
    }

	public InvtChargerListDAO getInvtChargerListDAO() {
		return invtChargerListDAO;
	}

	public void setInvtChargerListDAO(InvtChargerListDAO invtChargerListDAO) {
		this.invtChargerListDAO = invtChargerListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + invtChargerListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

