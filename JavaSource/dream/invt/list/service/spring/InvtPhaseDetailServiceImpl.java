package dream.invt.list.service.spring;

import common.bean.User;
import dream.invt.list.dao.InvtPhaseDetailDAO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.dto.InvtPhaseDetailDTO;
import dream.invt.list.service.InvtPhaseDetailService;

/**
 * 
 * @author kim2107
 * @version $Id: InvtPhaseDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="invtPhaseDetailServiceTarget"
 * @spring.txbn id="invtPhaseDetailService"
 * @spring.property name="invtPhaseDetailDAO" ref="invtPhaseDetailDAO"
 */
public class InvtPhaseDetailServiceImpl implements InvtPhaseDetailService
{
    private InvtPhaseDetailDAO invtPhaseDetailDAO = null;
    
    public InvtPhaseDetailDAO getInvtPhaseDetailDAO() {
		return invtPhaseDetailDAO;
	}

	public void setInvtPhaseDetailDAO(InvtPhaseDetailDAO invtPhaseDetailDAO) {
		this.invtPhaseDetailDAO = invtPhaseDetailDAO;
	}

	public InvtPhaseDetailDTO findDetail(InvtCommonDTO invtCommonDTO, User user)throws Exception
    {
        return invtPhaseDetailDAO.findDetail(invtCommonDTO, user);
    }
    
	public int updateDetail(InvtPhaseDetailDTO invtPhaseDetailDTO, InvtCommonDTO invtCommonDTO) throws Exception
    {        
        return invtPhaseDetailDAO.updateDetail(invtPhaseDetailDTO, invtCommonDTO);
    }
	
	public int insertDetail(InvtPhaseDetailDTO invtPhaseDetailDTO, InvtCommonDTO invtCommonDTO) throws Exception
    {        
        return invtPhaseDetailDAO.insertDetail( invtPhaseDetailDTO, invtCommonDTO);
    }

}
