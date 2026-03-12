package dream.part.iss.wo.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.iss.wo.dao.LovRecPartListDAO;
import dream.part.iss.wo.dto.LovRecPartListDTO;

/**
 * 질의 팝업
 * @author  hyosung
 * @version $Id: LovRecPartListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
 * @since   1.0
 * @spring.bean id="lovRecPartListDAOTarget"
 * @spring.txbn id="lovRecPartListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovRecPartListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovRecPartListDAO
{
    /**
     * 질의 검색
     * @author  hyosung
     * @version $Id: LovRecPartListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
     * @since   1.0
     * 
     * @param lovRecPartListDTO
     * @param loginUser
     * @return
     */
    public List findRecPartList(LovRecPartListDTO lovRecPartListDTO,User loginUser, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                  		");
        query.append("        '' seqNo                                    		");
        query.append("        ,recptstock_id recptstockId                    		");
        query.append("        ,(SELECT A.description FROM TAPLANT A INNER JOIN TAWAREHOUSE d ON A.plant = d.plant WHERE d.wcode_id = b.wcode_id) plantDesc    		");
        query.append("        ,(SELECT x.wname FROM TAWAREHOUSE x  WHERE x.wcode_id = b.wcode_id) wname    															");
        query.append("        ,c.part_no partNo                                    	");
        query.append("        ,c.description partDesc                               ");
        query.append("       ,(SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = c.comp_no                         ");
        query.append("         AND   pt.part_id = c.p_part_id                       ");
        query.append("       )              AS parentPart                           ");
        query.append("        ,b.spdate												");
        query.append("        ,b.seqno recSeqNo        								");
        query.append("FROM TARECPTSTOCK b INNER JOIN TAPARTS c ON b.part_id = c.part_id   ");
        query.append("WHERE 1 = 1                                           		");

        query.getAndDateQuery("replace(b.spdate,'-','')", lovRecPartListDTO.getRecDateFrom(), lovRecPartListDTO.getRecDateTo());
        query.getLikeQuery("b.seqno", lovRecPartListDTO.getRecStep());
        query.getCodeLikeQuery("b.wcode_id", "(SELECT x.wname FROM TAWAREHOUSE x  WHERE x.wcode_id = b.wcode_id)", lovRecPartListDTO.getWcodeId(), lovRecPartListDTO.getWname());
        
        query.getAndQuery("b.recptstock_status", conditionMap);
        query.getAndQuery("b.part_id", conditionMap);
        query.getAndQuery("b.wcode_id", conditionMap);

        query.append("ORDER BY spdate, c.part_no, b.seqno                                                       ");
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }

  
    
}