package dream.work.mng.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.mng.dao.LovMnginsListDAO;
import dream.work.mng.dto.LovMnginsListDTO;

/**
 * 관리검사 대상자 LOV
 * @author  hyosung
 * @version $Id: LovMnginsListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
 * @since   1.0
 * @spring.bean id="lovMnginsListDAOTarget"
 * @spring.txbn id="lovMnginsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovMnginsListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovMnginsListDAO
{
    /**
     * 관리검사 대상자 검색
     * @author  hyosung
     * @version $Id: LovMnginsListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
     * @since   1.0
     * 
     * @param lovMnginsListDTO
     * @param loginUser
     * @return
     */
    public List findWrkgrpList(LovMnginsListDTO lovMnginsListDTO,User loginUser, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("        ''                            seqNo       ");
        query.append("        ,x.comp_no                                ");
        query.append("        ,x.description                            ");
        query.append("        ,x.mnginslst_id                           ");
        query.append("        ,x.aploc_id                               ");
        query.append("        ,(SELECT a.description                    ");
        query.append("        FROM TAEQLOC a                            ");
        query.append("        WHERE a.comp_no=x.comp_no                 ");
        query.append("        AND a.eqloc_id=x.aploc_id                 ");
        query.append("        AND eqloc_lvl_type='F')     aplocDesc     ");
        query.append("FROM TAMNGINSLST x                                ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getLikeQuery("x.description", lovMnginsListDTO.getDescription());
        query.append("ORDER BY  x.mnginslst_id                          ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

  
    
}