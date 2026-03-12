package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.AssetListFuncinsHistListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 항행안전시설 - 성능확인점검이력 목록 dao
 * @author  kim21017
 * @version $Id: AssetListFuncinsHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetListFuncinsHistListDAOTarget"
 * @spring.txbn id="assetListFuncinsHistListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetListFuncinsHistListDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetListFuncinsHistListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetListFuncinsHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListFuncinsHistCommonDTO
     * @return List
     */
    public List findFuncinsHistList(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT  																	");
        query.append("    	'' 											AS isDelCheck 			");
        query.append("    	,'' 										AS seqNo 				");
        query.append("    	,x.close_date 								AS closeDate 			");
        query.append("    	,(SELECT emp_name 													");
        query.append("        FROM   TAEMP 														");
        query.append("        WHERE  emp_id = x.close_id)               AS closeName 			");
        query.append("    	,DECODE((SELECT count(1) 											");
        query.append("      	 	 FROM   TAPMINSPOINT 										");
        query.append("      	 	 WHERE  pminslist_id = x.pminslist_id 						");
        query.append("      	 	 AND    NVL(pm_point_rslt_status, 'ZZZ') <> 'GD')			");
        query.append("     			, 0, '합격', '불합격') 					AS isPass 				");
        query.append("    	,x.description 								AS insTitle 			");
        query.append("    	,x.pminslist_id 							AS pminslistId 			");
        query.append("FROM 	TAPMINSLIST x 														");
        query.append("    INNER JOIN TAPMLST z ON x.comp_no = z.comp_no AND x.pm_id = z.pm_id	");
        query.append("WHERE 1=1 																");
        query.append(this.getWhere(maEqMstrCommonDTO, loginUser));
        query.append("ORDER by x.close_date desc												");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: AssetListFuncinsHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListFuncinsHistCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getStringEqualQuery("x.comp_no", loginUser.getCompNo());
        query.getStringEqualQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
        query.getStringEqualQuery("z.work_kind", "FUNCINS");
//        query.getStringEqualQuery("z.is_last_version", "Y");
        query.getStringEqualQuery("x.pmsched_status", "C");
        
        return query.toString();
    }
    
    /**
     * find Total Count
     * @author  kim21017
     * @version $Id: AssetListFuncinsHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListFuncinsHistCommonDTO
     * @return List
     */
    public String findTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append(" SELECT								");
        query.append("        count(1)        				");
        query.append("FROM 	TAPMINSLIST x 														");
        query.append("    INNER JOIN TAPMLST z ON x.comp_no = z.comp_no AND x.pm_id = z.pm_id	");
        query.append("WHERE   1=1  																");
        query.append(this.getWhere(maEqMstrCommonDTO, loginUser));
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
}