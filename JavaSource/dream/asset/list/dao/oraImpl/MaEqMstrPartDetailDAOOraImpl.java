package dream.asset.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.list.dao.MaEqMstrPartDetailDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrPartDetailDTO;

/**
 * 구성자재 상세 dao
 * @author  kim21017
 * @version $Id: MaEqMstrPartDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrPartDetailDAOTarget"
 * @spring.txbn id="maEqMstrPartDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrPartDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqMstrPartDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqPartId
     * @param compNo
     * @return
     */
    public MaEqMstrPartDetailDTO findDetail(String equipId, String eqPartId, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

        query.append("SELECT												");
        query.append("       x.equip_id 			equipId,				");
        query.append("       x.eqpart_id 			eqPartId,				");
        query.append("       x.part_id 				partId,					");
        query.append("       (SELECT part_no								");
        query.append("          FROM TAPARTS								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND part_id = x.part_id) partNo,			");
        query.append("       (SELECT description||', '||pt_size				");
        query.append("          FROM TAPARTS								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND part_id = x.part_id) partDesc,			");
        query.append("       x.consist_qty			consistQty,				");
        query.append("       x.eqasmb_id			eqAsmbId,				");
        query.append("       (SELECT description							");
        query.append("          FROM TAEQASMB								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND eqasmb_id = x.eqasmb_id) eqAsmbDesc,	");
        query.append("       x.use_qty 				useQty,					");
        query.append("       x.issue_time 			issueTime,				");
        query.append("       x.issue_first_date 	issueFirstDate,			");
        query.append("       x.issue_last_date 		issueLastDate,			");
        query.append("       x.tot_maint_price 		totMaintPrice			");
        query.append("FROM   TAEQPART x										");
        query.append("WHERE	 x.eqpart_id 		= ?			                ");
        query.append("  AND  x.comp_no			= ?          				");
    
        Object[] objects = new Object[] {
        		eqPartId
        		,loginUser.getCompNo()
    	};
        
        MaEqMstrPartDetailDTO maEqMstrPartDetailDTO = 
        		(MaEqMstrPartDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaEqMstrPartDetailDTO()));
        
        return maEqMstrPartDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrPartDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqMstrPartDetailDTO maEqMstrPartDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAEQPART SET			");
    	query.append("	part_id					= ?	");
    	query.append("	,consist_qty			= ?	");
    	query.append("	,eqasmb_id				= ?	");
    	query.append("	,tot_maint_price		= ?	");
    	query.append("WHERE eqpart_id			= ?	");
    	query.append("  AND comp_no				= ?	");
    	
    	Object[] objects = new Object[] {
    			maEqMstrPartDetailDTO.getPartId(),
    			maEqMstrPartDetailDTO.getConsistQty(),
    			maEqMstrPartDetailDTO.getEqAsmbId(),
    			maEqMstrPartDetailDTO.getTotMaintPrice(),
    			maEqMstrPartDetailDTO.getEqPartId(),
    			maEqMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrPartDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqMstrPartDetailDTO maEqMstrPartDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQPART							");
    	query.append("	(comp_no,				eqpart_id,			");
    	query.append("	 eqasmb_id,				equip_id,			");
    	query.append("	 part_id,				consist_qty,		");
    	query.append("	 tot_maint_price							");
    	query.append("	)	VALUES									");
    	query.append("	(?,						?,					");
    	query.append("	 ?,						?,					");
    	query.append("	 ?,						?,					");
    	query.append("	 ?											");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			maEqMstrCommonDTO.getCompNo(),
    			maEqMstrPartDetailDTO.getEqPartId(),
    			maEqMstrPartDetailDTO.getEqAsmbId(),
    			maEqMstrPartDetailDTO.getEquipId(),
    			maEqMstrPartDetailDTO.getPartId(),
    			maEqMstrPartDetailDTO.getConsistQty(),
    			maEqMstrPartDetailDTO.getTotMaintPrice()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}