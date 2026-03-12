package enhance.kac.kpi.funcins.service;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.funcins.dto.KacKpiFuncInsDTO;


/**
 * 성능확인점검실적 service
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 */
public interface KacKpiFuncInsService
{     
    public List findList(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user);    
    
    public String findTotalCount(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user) throws Exception;
}
