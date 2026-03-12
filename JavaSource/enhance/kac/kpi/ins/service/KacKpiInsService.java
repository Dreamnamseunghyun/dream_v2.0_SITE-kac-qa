package enhance.kac.kpi.ins.service;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.ins.dto.KacKpiInsDTO;


/**
 * 성능점검실적 service
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 */
public interface KacKpiInsService
{     
    public List findList(KacKpiInsDTO kacKpiInsDTO, User user);    
    
    public String findTotalCount(KacKpiInsDTO kacKpiInsDTO, User user) throws Exception;
}
