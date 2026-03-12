package enhance.dymos.makpi.mawotopfive.service.spring;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.mawotopfive.dao.MaWoTopFiveListDAO;
import enhance.dymos.makpi.mawotopfive.dto.MaWoTopFiveCommonDTO;
import enhance.dymos.makpi.mawotopfive.service.MaWoTopFiveListService;

/**
 * top5 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaWoTopFiveListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoTopFiveListServiceTarget"
 * @spring.txbn id="maWoTopFiveListService"
 * @spring.property name="maWoTopFiveListDAO" ref="maWoTopFiveListDAO"
 */
public class MaWoTopFiveListServiceImpl implements MaWoTopFiveListService
{
    private MaWoTopFiveListDAO maWoTopFiveListDAO = null;

    public MaWoTopFiveListDAO getMaWoTopFiveListDAO() {
		return maWoTopFiveListDAO;
	}

	public void setMaWoTopFiveListDAO(MaWoTopFiveListDAO maWoTopFiveListDAO) {
		this.maWoTopFiveListDAO = maWoTopFiveListDAO;
	}

	public List findWoTopFiveList(MaWoTopFiveCommonDTO maWoTopFiveCommonDTO, User user)
    {      
        return maWoTopFiveListDAO.findWoTopFiveList(maWoTopFiveCommonDTO,user);
    }
	
}

