package dream.work.pm.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.MaPmMstrPartListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 사용자재 목록 dao
 * @author  jung7126
 * @version $Id: MaPmMstrPartListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maPmMstrPartListDAOTarget"
 * @spring.txbn id="maPmMstrPartListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmMstrPartListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPmMstrPartListDAO
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrPartListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findPartList(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT												");
        query.append("       '' 							seqNo,			");
        query.append("       '' 							isDelCheck,		");
        query.append("       (SELECT part_no								");
        query.append("          FROM TAPARTS								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND part_id = x.part_id) 	partNo,			");
        query.append("       (SELECT description||', '||pt_size				");
        query.append("          FROM TAPARTS								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND part_id = x.part_id) 	partDesc,		");
        query.append("       x.use_qty 						useQty,			");
        query.append("       x.pm_id 						pmId,			");
        query.append("       x.pm_part_id 					pmPartId		");
        query.append("FROM   TAPMPART x		 								");
        query.append("WHERE 1=1												");
        query.append(this.getWhere(maPmMstrCommonDTO,loginUser));
        
        query.append("ORDER BY x.part_id									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaPmMstrPartListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePartList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	String pmPartId=id;
    	
    	query.append("DELETE FROM TAPMPART							");
    	query.append("WHERE  pm_part_id 		= '"+pmPartId+"'	");
    	query.append("  AND  comp_no		= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.pm_id", maPmMstrCommonDTO.getPmId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maPmMstrCommonDTO.getPmPartId()))
        {
            query.getAndQuery("x.pm_part_id", maPmMstrCommonDTO.getPmPartId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}