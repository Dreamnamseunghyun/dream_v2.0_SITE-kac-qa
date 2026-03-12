package enhance.ottogi.mawo.malinepf.service.spring;

import common.bean.User;
import enhance.ottogi.mawo.malinepf.dao.MaWoLinepfDayDetailDAO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDayDetailDTO;
import enhance.ottogi.mawo.malinepf.service.MaWoLinepfDayDetailService;

/**
 * 라인작동내역 일별
 * @author kim2107
 * @version $Id: MaWoLinepfDayDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoLinepfDayDetailServiceTarget"
 * @spring.txbn id="maWoLinepfDayDetailService"
 * @spring.property name="maWoLinepfDayDetailDAO" ref="maWoLinepfDayDetailDAO"
 */
public class MaWoLinepfDayDetailServiceImpl implements MaWoLinepfDayDetailService
{
    private MaWoLinepfDayDetailDAO maWoLinepfDayDetailDAO = null;
    
    public MaWoLinepfDayDetailDAO getMaWoLinepfDayDetailDAO() {
		return maWoLinepfDayDetailDAO;
	}

	public void setMaWoLinepfDayDetailDAO(MaWoLinepfDayDetailDAO maWoLinepfDayDetailDAO) {
		this.maWoLinepfDayDetailDAO = maWoLinepfDayDetailDAO;
	}

    
	public int updateDetail(MaWoLinepfDayDetailDTO maWoLinepfDayDetailDTO, MaWoLinepfCommonDTO maWoLinepfCommonDTO) throws Exception
    {        
        return maWoLinepfDayDetailDAO.updateDetail(maWoLinepfDayDetailDTO, maWoLinepfCommonDTO);
    }

	public MaWoLinepfDayDetailDTO findDetail(MaWoLinepfCommonDTO maWoLinepfCommonDTO, User user) {
		
		return maWoLinepfDayDetailDAO.findDetail(maWoLinepfCommonDTO, user);
	}
}
