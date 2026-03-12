package enhance.kac.kpi.funcins.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.funcins.dao.KacKpiFuncInsDAO;
import enhance.kac.kpi.funcins.dto.KacKpiFuncInsDTO;
import enhance.kac.kpi.funcins.service.KacKpiFuncInsService;


/**
 * 성능확인점검실적  serviceimpl
 * @author ghlee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacKpiFuncInsServiceTarget"
 * @spring.txbn id="kacKpiFuncInsService"
 * @spring.property name="kacKpiFuncInsDAO" ref="kacKpiFuncInsDAO"
 */
public class KacKpiFuncInsServiceImpl implements KacKpiFuncInsService
{
    private KacKpiFuncInsDAO kacKpiFuncInsDAO = null;

    public KacKpiFuncInsDAO getKacKpiFuncInsDAO() {
		return kacKpiFuncInsDAO;
	}

	public void setKacKpiFuncInsDAO(KacKpiFuncInsDAO kacKpiFuncInsDAO) {
		this.kacKpiFuncInsDAO = kacKpiFuncInsDAO;
	}
	
	public List findList(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user)
    {      
        return kacKpiFuncInsDAO.findList(kacKpiFuncInsDTO, user);
    }

	public String findTotalCount(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user) throws Exception 
	{
		return kacKpiFuncInsDAO.findTotalCount(kacKpiFuncInsDTO, user);
	}
}