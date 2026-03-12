package enhance.kac.tech.pmi.service.spring;

import java.util.List;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.tech.pmi.dao.KacTechPmiDAO;
import enhance.kac.tech.pmi.dto.KacTechPmiDTO;
import enhance.kac.tech.pmi.service.KacTechPmiService;


/**
 * 성능점검일지 - serviceimpl
 * @author nhkim8548
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacTechPmiServiceTarget"
 * @spring.txbn id="kacTechPmiService"
 * @spring.property name="kacTechPmiDAO" ref="kacTechPmiDAO"
 */
public class KacTechPmiServiceImpl implements KacTechPmiService
{
    private KacTechPmiDAO kacTechPmiDAO = null;

    public KacTechPmiDAO getKacTechPmiDAO() {
		return kacTechPmiDAO;
	}

	public void setKacTechPmiDAO(KacTechPmiDAO kacTechPmiDAO) {
		this.kacTechPmiDAO = kacTechPmiDAO;
	}
	
	public List findList(KacTechPmiDTO kacTechPmiDTO, User user)
    {      
        return kacTechPmiDAO.findList(kacTechPmiDTO, user);
    }

	public String findTotalCount(KacTechPmiDTO kacTechPmiDTO, User user) throws Exception 
	{
		return kacTechPmiDAO.findTotalCount(kacTechPmiDTO, user);
	}

	public KacTechPmiDTO findDetail(KacTechPmiDTO kacTechPmiDTO, User user) {
		return (KacTechPmiDTO)CommonUtil.makeDetailFromList(kacTechPmiDAO.findList(kacTechPmiDTO, user), kacTechPmiDTO);
	}
}