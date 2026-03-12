package enhance.kac.kpi.ins.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.ins.dao.KacKpiInsDAO;
import enhance.kac.kpi.ins.dto.KacKpiInsDTO;
import enhance.kac.kpi.ins.service.KacKpiInsService;


/**
 * 성능점검실적  serviceimpl
 * @author ghlee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacKpiInsServiceTarget"
 * @spring.txbn id="kacKpiInsService"
 * @spring.property name="kacKpiInsDAO" ref="kacKpiInsDAO"
 */
public class KacKpiInsServiceImpl implements KacKpiInsService
{
    private KacKpiInsDAO kacKpiInsDAO = null;

    public KacKpiInsDAO getKacKpiInsDAO() {
		return kacKpiInsDAO;
	}

	public void setKacKpiInsDAO(KacKpiInsDAO kacKpiInsDAO) {
		this.kacKpiInsDAO = kacKpiInsDAO;
	}
	
	public List findList(KacKpiInsDTO kacKpiInsDTO, User user)
    {      
        return kacKpiInsDAO.findList(kacKpiInsDTO, user);
    }

	public String findTotalCount(KacKpiInsDTO kacKpiInsDTO, User user) throws Exception 
	{
		return kacKpiInsDAO.findTotalCount(kacKpiInsDTO, user);
	}
}