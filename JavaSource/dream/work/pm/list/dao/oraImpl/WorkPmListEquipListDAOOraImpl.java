package dream.work.pm.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.WorkPmListEquipListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 예방설비  dao
 * @author  kim21017
 * @version $Id: WorkPmListEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmListEquipListDAOTarget"
 * @spring.txbn id="workPmListEquipListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmListEquipListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmListEquipListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkPmListEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findEqList(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                		");
        query.append("       ''                             seqNo,            		");
        query.append("       ''                             isDelCheck,        		");
        query.append("       y.item_no equipNo,        								");
        query.append("       z.full_desc eqLocDesc,    								");
        query.append("       y.description equipDesc,        						");
        query.append("       x.pmequip_id                     pmEquipId,        	");
        query.append("       x.step_num                      stepNum,       		");
        query.append("       x.description                    description,       	");
        query.append("       x.is_active                       isActive,       		");
        query.append("       x.remark                          remark,				");
        query.append("       y.equip_id equipId              						");
        query.append("FROM   TAPMEQUIP x  INNER JOIN TAEQUIPMENT y ON x.comp_no = y.comp_no AND x.equip_id = y.equip_id      		");
        query.append("       LEFT OUTER JOIN TAEQLOC z ON y.comp_no = z.comp_no AND y.eqloc_id = z.eqloc_id                         ");
        query.append("WHERE  1=1                                                	");
        query.append(this.getWhere(maPmMstrCommonDTO,loginUser));
        query.append("ORDER BY x.pmequip_id, x.is_active		          			");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkPmListEquipListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteEqList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	String pmEquipId=id;
    	
    	query.append("DELETE FROM TAPMEQUIP							");
    	query.append("WHERE  pmequip_id 	= '"+pmEquipId+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.pm_id", maPmMstrCommonDTO.getPmId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maPmMstrCommonDTO.getPmEquipId()))
        {
            query.getAndQuery("x.pmequip_id", maPmMstrCommonDTO.getPmEquipId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}