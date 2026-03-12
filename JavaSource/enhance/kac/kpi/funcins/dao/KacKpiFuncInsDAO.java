package enhance.kac.kpi.funcins.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.funcins.dto.KacKpiFuncInsDTO;


/**
 * 성능확인점검실적 DAO
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 */
public interface KacKpiFuncInsDAO
{
    public List findList(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user);
    public String findTotalCount(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user) throws Exception;
}