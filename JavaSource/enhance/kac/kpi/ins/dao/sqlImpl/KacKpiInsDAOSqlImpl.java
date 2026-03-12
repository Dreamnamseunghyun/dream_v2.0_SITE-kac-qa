package enhance.kac.kpi.ins.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import enhance.kac.kpi.ins.dao.KacKpiInsDAO;
import enhance.kac.kpi.ins.dto.KacKpiInsDTO;

/**
 * 성능점검실적 DAO
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacKpiInsDAOTarget"
 * @spring.txbn id="kacKpiInsDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacKpiInsDAOSqlImpl extends BaseJdbcDaoSupportSql implements KacKpiInsDAO
{

    @Override
    public List findList(KacKpiInsDTO kacKpiInsDTO, User user) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String findTotalCount(KacKpiInsDTO kacKpiInsDTO, User user) throws Exception {
        // TODO Auto-generated method stub
        return null;
    }
}