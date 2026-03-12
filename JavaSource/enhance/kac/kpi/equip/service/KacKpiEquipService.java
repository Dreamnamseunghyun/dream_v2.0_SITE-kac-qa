package enhance.kac.kpi.equip.service;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.equip.dto.KacKpiEquipDTO;


/**
 * 시설목록 service
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 */
public interface KacKpiEquipService
{     
    public List findList(KacKpiEquipDTO kacKpiEquipDTO, User user);    
    
    public String findTotalCount(KacKpiEquipDTO kacKpiEquipDTO, User user) throws Exception;

	public KacKpiEquipDTO findDetail(KacKpiEquipDTO kacKpiEquipDTO, User user);
}
