package enhance.kac.kpi.funcins.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import enhance.kac.kpi.funcins.dao.KacKpiFuncInsDAO;
import enhance.kac.kpi.funcins.dto.KacKpiFuncInsDTO;

/**
 * 성능확인점검실적 DAO
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacKpiFuncInsDAOTarget"
 * @spring.txbn id="kacKpiFuncInsDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacKpiFuncInsDAOSqlImpl extends BaseJdbcDaoSupportSql implements KacKpiFuncInsDAO
{

    @Override
    public List findList(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String findTotalCount(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user) throws Exception {
        // TODO Auto-generated method stub
        return null;
    }
}