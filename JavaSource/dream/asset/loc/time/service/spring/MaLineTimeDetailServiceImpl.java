package dream.asset.loc.time.service.spring;

import common.bean.User;
import dream.asset.loc.time.dao.MaLineTimeDetailDAO;
import dream.asset.loc.time.dto.MaLineTimeDetailDTO;
import dream.asset.loc.time.service.MaLineTimeDetailService;

/**
 * 가동시간설정 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaLineTimeDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maLineTimeDetailServiceTarget"
 * @spring.txbn id="maLineTimeDetailService"
 * @spring.property name="maLineTimeDetailDAO" ref="maLineTimeDetailDAO"
 */
public class MaLineTimeDetailServiceImpl implements MaLineTimeDetailService
{
    private MaLineTimeDetailDAO maLineTimeDetailDAO = null;
    
    public MaLineTimeDetailDAO getMaLineTimeDetailDAO() {
		return maLineTimeDetailDAO;
	}

	public void setMaLineTimeDetailDAO(MaLineTimeDetailDAO maLineTimeDetailDAO) {
		this.maLineTimeDetailDAO = maLineTimeDetailDAO;
	}

	public MaLineTimeDetailDTO findDetail(String eqLocId,User user)throws Exception
    {
        return maLineTimeDetailDAO.findDetail(eqLocId,user);
    }
	
	public int updateDetail(MaLineTimeDetailDTO maLineTimeDetailDTO) throws Exception
    {        
        return maLineTimeDetailDAO.updateDetail(maLineTimeDetailDTO);
    }
}
