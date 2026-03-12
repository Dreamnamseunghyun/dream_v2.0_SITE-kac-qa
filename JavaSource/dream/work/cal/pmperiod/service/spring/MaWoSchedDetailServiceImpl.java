package dream.work.cal.pmperiod.service.spring;

import common.bean.User;
import dream.work.cal.pmperiod.dao.MaWoSchedDetailDAO;
import dream.work.cal.pmperiod.dto.MaWoSchedDetailDTO;
import dream.work.cal.pmperiod.service.MaWoSchedDetailService;

/**
 * 예방작업일정(기간) - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaWoSchedDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoSchedDetailServiceTarget"
 * @spring.txbn id="maWoSchedDetailService"
 * @spring.property name="maWoSchedDetailDAO" ref="maWoSchedDetailDAO"
 */
public class MaWoSchedDetailServiceImpl implements MaWoSchedDetailService
{
    private MaWoSchedDetailDAO maWoSchedDetailDAO = null;
    
    public MaWoSchedDetailDAO getMaWoSchedDetailDAO() {
		return maWoSchedDetailDAO;
	}

	public void setMaWoSchedDetailDAO(MaWoSchedDetailDAO maWoSchedDetailDAO) {
		this.maWoSchedDetailDAO = maWoSchedDetailDAO;
	}

	public MaWoSchedDetailDTO findDetail(String pmSchedId, User user)throws Exception
    {
        return maWoSchedDetailDAO.findDetail(pmSchedId, user);
    }
	
	public int updateDetail(MaWoSchedDetailDTO maWoSchedDetailDTO) throws Exception
    {        
        return maWoSchedDetailDAO.updateDetail(maWoSchedDetailDTO);
    }
	public int inputDetail(MaWoSchedDetailDTO maWoSchedDetailDTO) throws Exception
    {        
        return maWoSchedDetailDAO.inputDetail(maWoSchedDetailDTO);
    }
}
