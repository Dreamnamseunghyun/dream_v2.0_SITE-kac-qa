package enhance.dymos.makpi.mamonlocdn.service.spring;

import common.bean.User;
import enhance.dymos.makpi.mamonlocdn.dao.MaMonLocDnDetailDAO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnDetailDTO;
import enhance.dymos.makpi.mamonlocdn.service.MaMonLocDnDetailService;

/**
 * 월간보전지표 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaMonLocDnDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMonLocDnDetailServiceTarget"
 * @spring.txbn id="maMonLocDnDetailService"
 * @spring.property name="maMonLocDnDetailDAO" ref="maMonLocDnDetailDAO"
 */
public class MaMonLocDnDetailServiceImpl implements MaMonLocDnDetailService
{
    private MaMonLocDnDetailDAO maMonLocDnDetailDAO = null;
    
    public MaMonLocDnDetailDAO getMaMonLocDnDetailDAO() {
		return maMonLocDnDetailDAO;
	}

	public void setMaMonLocDnDetailDAO(MaMonLocDnDetailDAO maMonLocDnDetailDAO) {
		this.maMonLocDnDetailDAO = maMonLocDnDetailDAO;
	}

	public MaMonLocDnDetailDTO findDetail(MaMonLocDnChartDTO maMonLocDnChartDTO, User user)throws Exception
    {
        return maMonLocDnDetailDAO.findDetail(maMonLocDnChartDTO, user);
    }
    
	public int updateDetail(MaMonLocDnDetailDTO maMonLocDnDetailDTO, User user) throws Exception
    {        
        return maMonLocDnDetailDAO.updateDetail(maMonLocDnDetailDTO, user);
    }
}
