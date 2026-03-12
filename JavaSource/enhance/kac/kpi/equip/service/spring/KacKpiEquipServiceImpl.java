package enhance.kac.kpi.equip.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.equip.dao.KacKpiEquipDAO;
import enhance.kac.kpi.equip.dto.KacKpiEquipDTO;
import enhance.kac.kpi.equip.service.KacKpiEquipService;


/**
 * 시설목록  serviceimpl
 * @author euna0207
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacKpiEquipServiceTarget"
 * @spring.txbn id="kacKpiEquipService"
 * @spring.property name="kacKpiEquipDAO" ref="kacKpiEquipDAO"
 */
public class KacKpiEquipServiceImpl implements KacKpiEquipService
{
    private KacKpiEquipDAO kacKpiEquipDAO = null;

    public KacKpiEquipDAO getKacKpiEquipDAO() {
		return kacKpiEquipDAO;
	}

	public void setKacKpiEquipDAO(KacKpiEquipDAO kacKpiEquipDAO) {
		this.kacKpiEquipDAO = kacKpiEquipDAO;
	}
	
	public List findList(KacKpiEquipDTO kacKpiEquipDTO, User user)
    {      
        return kacKpiEquipDAO.findList(kacKpiEquipDTO, user);
    }

	public String findTotalCount(KacKpiEquipDTO kacKpiEquipDTO, User user) throws Exception 
	{
		return kacKpiEquipDAO.findTotalCount(kacKpiEquipDTO, user);
	}

	public KacKpiEquipDTO findDetail(KacKpiEquipDTO kacKpiEquipDTO, User user) {
		return kacKpiEquipDAO.findDetail(kacKpiEquipDTO, user);
	}
}