package enhance.kac.bd.mng.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.bd.mng.dao.KacBdEquipListDAO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;

/**
 * 예방설비  dao
 * @author  kim21017
 * @version $Id: KacBdEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="kacBdEquipListDAOTarget"
 * @spring.txbn id="kacBdEquipListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacBdEquipListDAOOraImpl extends BaseJdbcDaoSupportOra implements KacBdEquipListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: KacBdEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdCommonDTO
     * @param loginUser
     * @return List
     */
    public List findEqList(KacBdCommonDTO kacBdCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                		");
        query.append("       ''                             seqNo,            		");
        query.append("       ''                             isDelCheck,        		");
        query.append("       y.item_no 						equipNo,        		");
        query.append("       z.full_desc					eqLocDesc,    			");
        query.append("       y.description 					equipDesc,        		");
        query.append("       x.bdequip_id                   bdEquipId,        		");
        query.append("       x.remark                       remark					");
        query.append("  FROM TABDEQUIP x  											");
        query.append("		INNER JOIN TAEQUIPMENT y 								");
        query.append("			ON x.comp_no = y.comp_no 							");
        query.append("			AND x.equip_id = y.equip_id      					");
        query.append("      LEFT OUTER JOIN TAEQLOC z 								");
        query.append("      	ON x.comp_no = z.comp_no 							");
        query.append("      	AND x.eqloc_id = z.eqloc_id                         ");
        query.append("WHERE  1=1                                                	");
        query.append(this.getWhere(kacBdCommonDTO,loginUser));
        query.append("ORDER BY x.bdequip_id											");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: KacBdEquipListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteEqList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE FROM TABDEQUIP							");
    	query.append("WHERE  bdequip_id 	= '"+id+"'				");
    	query.append("  AND  comp_no		= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(KacBdCommonDTO kacBdCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	query.getAndQuery("x.bdlst_id", kacBdCommonDTO.getBdlstId());
    	if (!"".equals(kacBdCommonDTO.getBdEquipId()))
        {
            query.getAndQuery("x.bdequip_id", kacBdCommonDTO.getBdEquipId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}