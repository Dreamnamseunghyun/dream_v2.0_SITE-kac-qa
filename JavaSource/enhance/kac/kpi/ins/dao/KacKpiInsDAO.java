package enhance.kac.kpi.ins.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.ins.dto.KacKpiInsDTO;


/**
 * 성능점검실적 DAO
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 */
public interface KacKpiInsDAO
{
    public List findList(KacKpiInsDTO kacKpiInsDTO, User user);
    public String findTotalCount(KacKpiInsDTO kacKpiInsDTO, User user) throws Exception;
}