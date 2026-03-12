package dream.invt.list.service.spring;

import common.bean.User;
import dream.invt.list.dao.InvtChargerDetailDAO;
import dream.invt.list.dto.InvtChargerDetailDTO;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.service.InvtChargerDetailService;


/**
 * 감독관
 * @author kim2107
 * @version $Id: InvtChargerDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="invtChargerDetailServiceTarget"
 * @spring.txbn id="invtChargerDetailService"
 * @spring.property name="invtChargerDetailDAO" ref="invtChargerDetailDAO"
 */
public class InvtChargerDetailServiceImpl implements InvtChargerDetailService
{
    private InvtChargerDetailDAO invtChargerDetailDAO = null;
    
    public InvtChargerDetailDAO getInvtChargerDetailDAO() {
		return invtChargerDetailDAO;
	}

	public void setInvtChargerDetailDAO(InvtChargerDetailDAO invtChargerDetailDAO) {
		this.invtChargerDetailDAO = invtChargerDetailDAO;
	}

	public InvtChargerDetailDTO findDetail(InvtCommonDTO invtCommonDTO, InvtChargerListDTO invtChargerListDTO,User user)throws Exception
    {
        return invtChargerDetailDAO.findDetail(invtCommonDTO, invtChargerListDTO,user);
    }
    
	public int updateDetail(InvtChargerDetailDTO invtChargerDetailDTO, InvtCommonDTO invtCommonDTO) throws Exception
    {        
        return invtChargerDetailDAO.updateDetail(invtChargerDetailDTO, invtCommonDTO);
    }
	public int insertDetail(InvtChargerDetailDTO invtChargerDetailDTO, InvtCommonDTO invtCommonDTO) throws Exception
    {        
        return invtChargerDetailDAO.insertDetail( invtChargerDetailDTO, invtCommonDTO);
    }
}
