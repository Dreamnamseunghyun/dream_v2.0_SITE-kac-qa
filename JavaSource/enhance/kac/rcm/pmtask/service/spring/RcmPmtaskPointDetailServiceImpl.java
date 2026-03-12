package enhance.kac.rcm.pmtask.service.spring;

import common.bean.User;
import enhance.kac.rcm.pmtask.dao.RcmPmtaskPointDetailDAO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointDetailDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;
import enhance.kac.rcm.pmtask.service.RcmPmtaskPointDetailService;

/**
 * RCM 예방업무적용 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="rcmPmtaskPointDetailServiceTarget"
 * @spring.txbn id="rcmPmtaskPointDetailService"
 * @spring.property name="rcmPmtaskPointDetailDAO" ref="rcmPmtaskPointDetailDAO"
 */
public class RcmPmtaskPointDetailServiceImpl implements RcmPmtaskPointDetailService
{
    private RcmPmtaskPointDetailDAO rcmPmtaskPointDetailDAO = null;
    
    public RcmPmtaskPointDetailDAO getRcmPmtaskPointDetailDAO() 
    {
		return rcmPmtaskPointDetailDAO;
	}

	public void setRcmPmtaskPointDetailDAO(RcmPmtaskPointDetailDAO rcmPmtaskPointDetailDAO) 
	{
		this.rcmPmtaskPointDetailDAO = rcmPmtaskPointDetailDAO;
	}

	public RcmPmtaskPointDetailDTO findDetail(RcmPmtaskPointListDTO rcmPmtaskPointListDTO, User loginUser)throws Exception
    {
        return rcmPmtaskPointDetailDAO.findDetail(rcmPmtaskPointListDTO, loginUser);
    }
    
	public int updateDetail(RcmPmtaskPointDetailDTO rcmPmtaskPointDetailDTO, User loginUser) throws Exception
    {        
        return rcmPmtaskPointDetailDAO.updateDetail(rcmPmtaskPointDetailDTO, loginUser);
    }
	
}
