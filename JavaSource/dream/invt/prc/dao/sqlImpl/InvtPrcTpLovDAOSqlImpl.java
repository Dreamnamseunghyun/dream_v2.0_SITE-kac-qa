package dream.invt.prc.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.invt.prc.dao.InvtPrcTpLovDAO;
import dream.invt.prc.dto.InvtPrcTpLovDTO;

/**
 * 구매절차 팝업
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="invtPrcTpLovDAOTarget"
 * @spring.txbn id="invtPrcTpLovDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtPrcTpLovDAOSqlImpl extends BaseJdbcDaoSupportOra implements InvtPrcTpLovDAO
{

    @Override
    public List findTaskMapAcList(InvtPrcTpLovDTO invtPrcTpLovDTO, User loginUser,  Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                     ");
        query.append("       invtprctp_id        ");
        query.append("       ,invtprctp_no      ");
        query.append("       ,description         ");
        query.append("FROM TAINVTPRCTP    ");
        query.append("WHERE 1=1                ");
        query.getAndQuery("comp_no", conditionMap);
        query.getAndQuery("is_use", conditionMap);
        query.getLikeQuery("description", invtPrcTpLovDTO.getDescription());
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}