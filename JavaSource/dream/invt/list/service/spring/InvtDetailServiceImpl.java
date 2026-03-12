package dream.invt.list.service.spring;

import common.bean.User;
import dream.invt.list.dao.InvtDetailDAO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.dto.InvtDetailDTO;
import dream.invt.list.service.InvtDetailService;

/**
 * 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: InvtDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="invtDetailServiceTarget"
 * @spring.txbn id="invtDetailService"
 * @spring.property name="invtDetailDAO" ref="invtDetailDAO"
 */
public class InvtDetailServiceImpl implements InvtDetailService
{
    private InvtDetailDAO invtDetailDAO = null;
    
    public InvtDetailDAO getInvtDetailDAO() {
		return invtDetailDAO;
	}

	public void setInvtDetailDAO(InvtDetailDAO invtDetailDAO) {
		this.invtDetailDAO = invtDetailDAO;
	}

	public InvtDetailDTO findDetail(InvtCommonDTO invtCommonDTO, User user)throws Exception
    {
        return invtDetailDAO.findDetail(invtCommonDTO, user);
    }
	
	public int updateDetail(InvtDetailDTO invtDetailDTO, User user) throws Exception
    {        
		this.insertPhase(invtDetailDTO, user);
		
        return invtDetailDAO.updateDetail(invtDetailDTO);
    }

	public int insertDetail(InvtDetailDTO invtDetailDTO, User user) throws Exception
    {        
		invtDetailDAO.insertPhase(invtDetailDTO, user);
		
        return invtDetailDAO.insertDetail(invtDetailDTO);
    }
	
	public void insertPhase(InvtDetailDTO invtDetailDTO, User user)
	{
		InvtCommonDTO invtCommonDTO = new InvtCommonDTO();
		invtCommonDTO.setInvtlistId(invtDetailDTO.getInvtlistId());
		
		InvtDetailDTO currentDTO = invtDetailDAO.findDetail(invtCommonDTO, user);
		
		if("W".equals(currentDTO.getInvtlistStatus()) && !(invtDetailDTO.getInvtprctpId()).equals(currentDTO.getInvtprctpId()))
		{
			invtDetailDAO.deletePhase(invtDetailDTO, user);
			
			invtDetailDAO.insertPhase(invtDetailDTO, user);
		}
	}
}
