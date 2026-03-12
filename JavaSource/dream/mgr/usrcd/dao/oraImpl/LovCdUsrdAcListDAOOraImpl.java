package dream.mgr.usrcd.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.mgr.usrcd.dao.LovCdUsrdAcListDAO;
import dream.mgr.usrcd.dto.LovCdUsrdAcListDTO;

/**
 * 상세코드 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovCdUsrdAcListDAOTarget"
 * @spring.txbn id="lovCdUsrdAcListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovCdUsrdAcListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovCdUsrdAcListDAO
{
    /**
     * 검색
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovCdUsrdAcListDTO
     * @param loginUser
     * @return
     */
    public List findCdUsrdList(LovCdUsrdAcListDTO lovCdUsrdAcListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                         ");
        query.append("       cdusrd_id               ");
        query.append("      , cdusrd_no              ");
        query.append("      , description            ");
        query.append("FROM   TACDUSRD                ");
        query.append("WHERE 1=1						 ");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        query.getLikeQuery("cdusrm_id", lovCdUsrdAcListDTO.getCdUsrmId());

        query.append("ORDER by cdusrd_no             ");
        
        return getJdbcTemplate().queryForList(query.toString());
        
    }

	@Override
	public List findCdUsrdAcList(LovCdUsrdAcListDTO lovCdUsrdAcListDTO, User user, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                                        ");
        query.append("       x.cdusrd_id           AS CDUSRD_ID     ");
        query.append("      , x.cdusrd_no          AS cdusrd_no     ");
        query.append("      , x.description        AS description   ");
        query.append("FROM  TACDUSRD x  INNER JOIN TACDUSRM  y      ");
        query.append("ON x.cdusrm_id = y.cdusrm_id     ");
        query.append("WHERE 1=1                        ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.is_use", conditionMap);
        query.getAndQuery("y.dir_type", conditionMap);
        query.getLikeQuery("x.cdusrm_id", lovCdUsrdAcListDTO.getCdUsrmId());
        query.getLikeQuery("x.cdusrd_no", lovCdUsrdAcListDTO.getCdUsrdNo());
        query.getLikeQuery("x.description", lovCdUsrdAcListDTO.getCdUsrdDesc());
        
        query.append("ORDER by x.cdusrd_no               ");
        
        return getJdbcTemplate().queryForList(query.toString());
        
	}
}