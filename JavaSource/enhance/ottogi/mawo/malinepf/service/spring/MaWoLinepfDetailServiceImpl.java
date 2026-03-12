package enhance.ottogi.mawo.malinepf.service.spring;

import enhance.ottogi.mawo.malinepf.dao.MaWoLinepfDetailDAO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDetailDTO;
import enhance.ottogi.mawo.malinepf.service.MaWoLinepfDetailService;

/**
 * 라인작동내역 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaWoLinepfDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoLinepfDetailServiceTarget"
 * @spring.txbn id="maWoLinepfDetailService"
 * @spring.property name="maWoLinepfDetailDAO" ref="maWoLinepfDetailDAO"
 */
public class MaWoLinepfDetailServiceImpl implements MaWoLinepfDetailService
{
    private MaWoLinepfDetailDAO maWoLinepfDetailDAO = null;

	public MaWoLinepfDetailDAO getMaWoLinepfDetailDAO() {
		return maWoLinepfDetailDAO;
	}

	public void setMaWoLinepfDetailDAO(MaWoLinepfDetailDAO maWoLinepfDetailDAO) {
		this.maWoLinepfDetailDAO = maWoLinepfDetailDAO;
	}

	public MaWoLinepfDetailDTO findDetail(MaWoLinepfCommonDTO maWoLinepfCommonDTO)throws Exception
    {
        return maWoLinepfDetailDAO.findDetail(maWoLinepfCommonDTO);
    }
	
	public int updateDetail(MaWoLinepfDetailDTO maWoLinepfDetailDTO) throws Exception
    {        
        return maWoLinepfDetailDAO.updateDetail(maWoLinepfDetailDTO);
    }
}
