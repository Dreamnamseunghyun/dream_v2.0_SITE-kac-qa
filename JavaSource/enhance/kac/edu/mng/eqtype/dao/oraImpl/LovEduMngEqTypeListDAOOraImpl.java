package enhance.kac.edu.mng.eqtype.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.eqtype.dao.LovEduMngEqTypeListDAO;
import enhance.kac.edu.mng.eqtype.dto.LovEduMngEqTypeListDTO;

/**
 * @author  hyosung
 * @version LovEduMngEqTypeListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduMngEqTypeListDAOTarget"
 * @spring.txbn id="lovEduMngEqTypeListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduMngEqTypeListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduMngEqTypeListDAO
{
    public List findList(LovEduMngEqTypeListDTO lovEduMngEqTypeListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("      x.edueqtype_no            AS eduEqTypeNo    ");
        query.append("      ,x.description            AS eduEqTypeDesc  ");
        query.append("      ,x.print_desc             AS eduPrintDesc   ");
        query.append("      ,x.is_use                 AS isUse          ");
        query.append("      ,x.edueqtype_id           AS eduEqTypeId    ");
        query.append("FROM  TAEDUEQTYPE x                               ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.is_use = 'Y'                              ");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getLikeQuery("x.edueqtype_no", lovEduMngEqTypeListDTO.getFilterEduEqTypeNo());
        query.getLikeQuery("x.description", lovEduMngEqTypeListDTO.getFilterEduEqTypeDesc());
        query.append("ORDER BY x.edueqtype_no                             ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}
