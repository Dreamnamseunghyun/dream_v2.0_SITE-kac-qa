package dream.asset.categ.list.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;

import dream.asset.categ.list.dao.LovEqCtgAsmbListDAO;
import dream.asset.categ.list.dto.LovEqCtgAsmbListDTO;

/**
 * 설비종류 작업부위 팝업
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovEqCtgAsmbListDAOTarget"
 * @spring.txbn id="lovEqCtgAsmbListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEqCtgAsmbListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovEqCtgAsmbListDAO
{
    /**
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEqCtgAsmbListDTO
     * @param loginUser
     * @return
     */
    public List findEqCtgAsmbList(LovEqCtgAsmbListDTO lovEqCtgAsmbListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT eq_ctg_asmb_id AS EQCTGASMBID,							");
        query.append("       description	AS description,							");
        query.append("       remark			AS remark								");
        query.append("FROM   TAEQCTGASMB x											");
        query.append("WHERE  comp_no  ='"+ loginUser.getCompNo()+"'					");
        query.append("  AND  eqctg_id  ='"+ lovEqCtgAsmbListDTO.getExtCode1()+"'	");
        query.getLikeQuery("description", lovEqCtgAsmbListDTO.getEqCtgAsmbDesc());
        query.append("ORDER BY ISNULL(ord_no, '99999999')												");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    @Override
    public List findEqCtgAsmbACList(LovEqCtgAsmbListDTO lovEqCtgAsmbListDTO, User loginUser, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT");
        query.append("       eq_ctg_asmb_id      AS eq_ctg_asmb_id           ");
        query.append("       ,description            AS description                  ");
        query.append("       ,remark                 AS remark                         ");
        query.append("FROM   TAEQCTGASMB x                                       ");
        query.append("WHERE  1=1                                                       ");
        query.getAndQuery("comp_no", conditionMap);
        query.getAndQuery("eqctg_id", conditionMap);
        query.getLikeQuery("description", lovEqCtgAsmbListDTO.getEqCtgAsmbDesc());
        query.append("ORDER BY 1                                               ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}