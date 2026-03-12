package dream.asset.list.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.LovEqAsmbListDAO;
import dream.asset.list.dto.LovEqAsmbListDTO;

/**
 * 설비부위 팝업
 * @author  hyosun
 * @version $Id: LovEqAsmbListDAO.java,v 1.0 2016/01/18 00:16:44 hyosun Exp $
 * @since   1.0
 * @spring.bean id="lovEqAsmbListDAOTarget"
 * @spring.txbn id="lovEqAsmbListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEqAsmbListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEqAsmbListDAO
{

     /**
     * 설비부위 검색
     * @author  hyosun
     * @version $Id: LovEqAsmbListDAO.java,v 1.0 2016/01/18 00:16:44 hyosun Exp $
     * @since   1.0
     * 
     * @param lovEqAsmbListDTO
     * @param user
     * @param conditionMap
     * @return
     */
    public List findEqAsmbAcList(LovEqAsmbListDTO lovEqAsmbListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("SELECT                                                   ");
        query.append("       eqasmb_id                                         ");
        query.append("       ,description                                      ");
        query.append("       ,is_eqtype_asmb                                   ");
        query.append("FROM TAEQASMB                                            ");
        query.append("WHERE 1=1                                                ");
        query.getAndQuery("comp_no",user.getCompNo());
        query.getLikeQuery("description", lovEqAsmbListDTO.getEqAsmbDesc());
        query.getLikeQuery("equip_id", lovEqAsmbListDTO.getEquipId());
        query.getAndQuery("equip_id", conditionMap);
        query.append("ORDER BY ord_no                                          ");
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    
}