package enhance.ottogi.mawo.malinepf.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import enhance.ottogi.mawo.malinepf.dao.MaWoLinepfListDAO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.service.MaWoLinepfListService;

/**
 * 라인가동내역 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaWoLinepfListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoLinepfListServiceTarget"
 * @spring.txbn id="maWoLinepfListService"
 * @spring.property name="maWoLinepfListDAO" ref="maWoLinepfListDAO"
 */
public class MaWoLinepfListServiceImpl implements MaWoLinepfListService
{
    private MaWoLinepfListDAO maWoLinepfListDAO = null;

    public MaWoLinepfListDAO getMaWoLinepfListDAO() {
		return maWoLinepfListDAO;
	}

	public void setMaWoLinepfListDAO(MaWoLinepfListDAO maWoLinepfListDAO) {
		this.maWoLinepfListDAO = maWoLinepfListDAO;
	}

	public List findWoLinepfList(MaWoLinepfCommonDTO maWoLinepfCommonDTO)
    {      
        return maWoLinepfListDAO.findWoLinepfList(maWoLinepfCommonDTO);
    }

}

