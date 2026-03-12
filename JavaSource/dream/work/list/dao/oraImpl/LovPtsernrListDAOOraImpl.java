package dream.work.list.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.list.dao.LovPtsernrListDAO;
import dream.work.list.dto.LovPtsernrListDTO;

/**
 * 투입부품시리얼 - LOV dao
 * @author  hyosung
 * @version LovPtsernrListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovPtsernrListDAOTarget"
 * @spring.txbn id="lovPtsernrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovPtsernrListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovPtsernrListDAO
{
    public List findList(LovPtsernrListDTO lovPtsernrListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
      
        query.append("SELECT 													");
        query.append("        x.comp_no       									");
        query.append("        ,x.ptsernr_id           							");
        query.append("        ,x.part_id              							");
        query.append("		  ,(SELECT a.description 							");
        query.append("        FROM TAPARTS a 									");
        query.append("        WHERE comp_no=x.comp_no 							");
        query.append("        AND a.part_id=x.part_id)        partDesc			");
        query.append("        ,x.wcode_id             							");
        query.append("		  ,(SELECT a.wname 									");
        query.append("         FROM TAWAREHOUSE a 								");
        query.append("         WHERE a.wcode_id=x.wcode_id)   wname				");
        query.append("        ,x.sernr                							");
        query.append("        ,x.serge                							");
        query.append("        ,x.charg                 							");
        query.append("        ,x.ptsernr_status       							");
        query.append("FROM TAPTSERNR x											");
        query.append("WHERE 1=1													");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getAndQuery("x.part_id", conditionMap);
        query.getAndQuery("x.wcode_id", conditionMap);
        query.getAndQuery("x.ptsernr_status", conditionMap);
        
        query.append("ORDER BY x.ptsernr_id DESC							 	");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}