package dream.asset.loc.list.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.loc.list.dao.LovEqLocListDAO;
import dream.asset.loc.list.dto.LovEqLocListDTO;

/**
 * 위치분류검색 팝업
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovEqLocListDAOTarget"
 * @spring.txbn id="lovEqLocListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEqLocListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEqLocListDAO
{
    /**
     * 위치분류
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEqLocListDTO
     * @return
     */
    public List findEqLocList(LovEqLocListDTO lovEqLocListDTO, User loginUser, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																		");
        query.append("		eqloc_id as id,															");//TreeGrid 출력시 id 필수 
        query.append("		eqloc_id               AS eqLocId,										");
        query.append("		eqloc_no               AS eqLocNo,										");
        query.append("		''						 AS seqNo,										");
        query.append("		SFACODE_TO_DESC(eqloc_lvl_type,'EQLOC_LVL_TYPE','SYS','','"+loginUser.getLangId()+"')	eqLocLvlType,	");
        query.append("		full_desc              AS fullDesc,										");
        query.append("		x.p_eqloc_id pEqlocId,													");
        query.append("		MIN(LEVEL) OVER( ORDER BY eqloc_id) as minLvl,							");
        query.append("		level,																	");
        query.append("		is_lowest_lvl isLowestLvl												");
        query.append("FROM TAEQLOC x																");
        query.append("WHERE 1=1																		");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        query.getAndQuery("is_use", "Y");
        query.getLikeQuery("full_desc", lovEqLocListDTO.getFullDesc());
        query.getSysCdQuery("x.eqloc_lvl_type", lovEqLocListDTO.getEqLocLvlType(), lovEqLocListDTO.getEqLocLvlTypeDesc(), "EQLOC_LVL_TYPE", loginUser.getCompNo(),loginUser.getLangId());
		// conditionMap
		query.getAndQuery("x.eqloc_lvl_type", conditionMap);
        query.append(" START WITH p_eqloc_id = '0'                                      ");
        query.append(" CONNECT BY PRIOR eqloc_id = p_eqloc_id                           ");
        
        query.append("ORDER BY x.lvl, x.ord_no");

        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * 위치분류 AC
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEqLocListDTO
     * @return
     */
    public List findEqLocAcList(LovEqLocListDTO lovEqLocListDTO, User loginUser, Map<String, String> columnMap,
			Map<String, String> conditionMap) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																		");
        query.append("		eqloc_id as id,															");//TreeGrid 출력시 id 필수 
        query.append("		eqloc_id               AS eqloc_id,										");
        query.append("		eqloc_no               AS eqLocNo,										");
        query.append("		''						 AS seqNo,										");
        query.append("		SFACODE_TO_DESC(eqloc_lvl_type,'EQLOC_LVL_TYPE','SYS','','"+loginUser.getLangId()+"')	eqLocLvlType,	");
        query.append("		full_desc              AS full_desc,									");
        query.append("		x.p_eqloc_id pEqlocId,													");
        query.append("		MIN(LEVEL) OVER( ORDER BY  eqloc_id) as minLvl,							");
        query.append("		level,																	");
        query.append("		NVL(is_lowest_lvl,'Y') isLowestLvl												");
        query.append("FROM TAEQLOC x																");
        query.append("WHERE 1=1																		");
        query.getAndQuery("comp_no", conditionMap);
        query.getAndQuery("eqloc_lvl_type", conditionMap);
        query.getAndQuery("is_lowest_lvl", conditionMap);
        query.getAndQuery("is_use", "Y");
        query.getLikeQuery("full_desc", lovEqLocListDTO.getFullDesc());
        query.getSysCdQuery("eqloc_lvl_type", lovEqLocListDTO.getEqLocLvlType(), lovEqLocListDTO.getEqLocLvlTypeDesc(), "EQLOC_LVL_TYPE", loginUser.getCompNo(),loginUser.getLangId());
        query.append(" START WITH p_eqloc_id = '0'                                      ");
        query.append(" CONNECT BY PRIOR eqloc_id = p_eqloc_id                           ");
        query.append("ORDER BY x.lvl, x.ord_no");

        return getJdbcTemplate().queryForList(query.toString());
    }
}