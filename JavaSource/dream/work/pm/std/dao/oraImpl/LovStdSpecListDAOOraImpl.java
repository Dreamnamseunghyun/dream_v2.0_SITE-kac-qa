package dream.work.pm.std.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.LovStdSpecListDAO;
import dream.work.pm.std.dto.LovStdSpecListDTO;

/**
 * 표준재원 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovStdSpecListDAOTarget"
 * @spring.txbn id="lovStdSpecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovStdSpecListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovStdSpecListDAO
{
   
	@Override
	public List findStdSpecAcList(LovStdSpecListDTO lovStdSpecListDTO, User user, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
        
		
		query.append("SELECT                                                    ");
		query.append("       y.stwrk_id           stwrkId,                      ");
		query.append("       y.stdeqspec_id       stdeqspecId,      			");
		query.append("       x.description,                  					");
		query.append("       y.categ              categ,                        ");
		query.append("       y.prompt             prompt,                    	");
		query.append("       y.response           response,                    	");
		query.append("       y.uom                uom                        	");
		query.append("FROM   TASTWRKLST x INNER JOIN TASTDEQSPEC y ON x.stwrk_id = y.stwrk_id AND x.comp_no = y.comp_no   	");
		query.append("WHERE 1=1                           					    ");
		query.getAndQuery("x.stwrk_id", conditionMap);
		query.getAndQuery("x.eqctg_id", conditionMap);       
        
		query.getAndQuery("x.comp_no", user.getCompNo());
//        if(!"".equals(lovStdSpecListDTO.getWoType()))
//        {
//        	query.append("AND UPPER(SFACODE_TO_DESC(x.wo_type, 'WO_TYPE', 'SYS', x.comp_no, '"+user.getLang()+"'))  LIKE UPPER('%"+lovStdSpecListDTO.getWoType()+"%')		");
//        }
        
        query.append("ORDER by description, stdeqspec_id  ");
        
        return getJdbcTemplate().queryForList(query.toString());
        
	}
}