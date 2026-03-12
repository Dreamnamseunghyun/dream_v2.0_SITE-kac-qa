package dream.invt.list.service.spring;

import common.bean.User;
import dream.invt.list.dao.InvtPrcDetailDAO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.dto.InvtPrcDetailDTO;
import dream.invt.list.service.InvtPrcDetailService;
import dream.pers.appreq.dto.AppReqDetailDTO;

/**
 * 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: InvtPrcDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="invtPrcDetailServiceTarget"
 * @spring.txbn id="invtPrcDetailService"
 * @spring.property name="invtPrcDetailDAO" ref="invtPrcDetailDAO"
 */
public class InvtPrcDetailServiceImpl implements InvtPrcDetailService
{
    private InvtPrcDetailDAO invtPrcDetailDAO = null;
    
    public InvtPrcDetailDAO getInvtPrcDetailDAO() {
		return invtPrcDetailDAO;
	}

	public void setInvtPrcDetailDAO(InvtPrcDetailDAO invtPrcDetailDAO) {
		this.invtPrcDetailDAO = invtPrcDetailDAO;
	}

	public InvtPrcDetailDTO findDetail(InvtCommonDTO invtCommonDTO, User user)throws Exception
    {
        return invtPrcDetailDAO.findDetail(invtCommonDTO, user);
    }
	
	public int updateDetail(InvtPrcDetailDTO invtPrcDetailDTO, User user) throws Exception
    {        
        return invtPrcDetailDAO.updateDetail(invtPrcDetailDTO, user);
    }

	public int insertDetail(InvtPrcDetailDTO invtPrcDetailDTO, User user) throws Exception
    {        
		invtPrcDetailDAO.insertPhase(invtPrcDetailDTO, user);

        return 0;
    }

	public void appProcess(AppReqDetailDTO appReqDetailDTO)
    {
        /**
         * apprType : INVTPRC
         * apprStatus : C(결재완료), D(결재반려)
         * objectId : KEY ID
         */
        
	    invtPrcDetailDAO.setStatus(appReqDetailDTO);
        //헤더 상태변경
	    invtPrcDetailDAO.updateInvtListStatus(appReqDetailDTO);
    }
}
