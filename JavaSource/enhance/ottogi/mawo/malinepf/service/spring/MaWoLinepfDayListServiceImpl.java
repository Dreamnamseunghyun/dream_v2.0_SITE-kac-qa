package enhance.ottogi.mawo.malinepf.service.spring;

import java.util.List;

import common.bean.User;
import enhance.ottogi.mawo.malinepf.dao.MaWoLinepfDayListDAO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.service.MaWoLinepfDayListService;

/**
 * 작업결과 작업자 목록
 * @author kim21017
 * @version $Id: MaWoLinepfDayListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoLinepfDayListServiceTarget"
 * @spring.txbn id="maWoLinepfDayListService"
 * @spring.property name="maWoLinepfDayListDAO" ref="maWoLinepfDayListDAO"
 */
public class MaWoLinepfDayListServiceImpl implements MaWoLinepfDayListService
{
    private MaWoLinepfDayListDAO maWoLinepfDayListDAO = null;


	public List findCraftList(MaWoLinepfCommonDTO maWoLinepfCommonDTO, User loginUser)
    {      
        return maWoLinepfDayListDAO.findCraftList(maWoLinepfCommonDTO, loginUser);
    }

	public MaWoLinepfDayListDAO getMaWoLinepfDayListDAO() {
		return maWoLinepfDayListDAO;
	}

	public void setMaWoLinepfDayListDAO(MaWoLinepfDayListDAO maWoLinepfDayListDAO) {
		this.maWoLinepfDayListDAO = maWoLinepfDayListDAO;
	}

}

