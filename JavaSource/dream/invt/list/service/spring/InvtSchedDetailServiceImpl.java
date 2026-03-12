package dream.invt.list.service.spring;

import common.bean.User;
import dream.invt.list.dao.InvtSchedDetailDAO;
import dream.invt.list.dto.InvtSchedDetailDTO;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.service.InvtSchedDetailService;


/**
 * 감독관
 * @author kim2107
 * @version $Id: InvtSchedDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="invtSchedDetailServiceTarget"
 * @spring.txbn id="invtSchedDetailService"
 * @spring.property name="invtSchedDetailDAO" ref="invtSchedDetailDAO"
 */
public class InvtSchedDetailServiceImpl implements InvtSchedDetailService
{
    private InvtSchedDetailDAO invtSchedDetailDAO = null;
    
    public InvtSchedDetailDAO getInvtSchedDetailDAO() {
		return invtSchedDetailDAO;
	}

	public void setInvtSchedDetailDAO(InvtSchedDetailDAO invtSchedDetailDAO) {
		this.invtSchedDetailDAO = invtSchedDetailDAO;
	}

	public InvtSchedDetailDTO findDetail(InvtCommonDTO invtCommonDTO, InvtSchedListDTO invtSchedListDTO,User user)throws Exception
    {
        return invtSchedDetailDAO.findDetail(invtCommonDTO, invtSchedListDTO,user);
    }
    
	public int updateDetail(InvtSchedDetailDTO invtSchedDetailDTO, InvtCommonDTO invtCommonDTO) throws Exception
    {        
        return invtSchedDetailDAO.updateDetail(invtSchedDetailDTO, invtCommonDTO);
    }
	public int insertDetail(InvtSchedDetailDTO invtSchedDetailDTO, InvtCommonDTO invtCommonDTO) throws Exception
    {        
        return invtSchedDetailDAO.insertDetail( invtSchedDetailDTO, invtCommonDTO);
    }
}
