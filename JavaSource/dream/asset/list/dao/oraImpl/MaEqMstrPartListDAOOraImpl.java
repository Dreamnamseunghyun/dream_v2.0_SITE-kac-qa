package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.MaEqMstrPartListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrPartListDTO;

/**
 * 구성자재 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrPartListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrPartListDAOTarget"
 * @spring.txbn id="maEqMstrPartListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrPartListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqMstrPartListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrPartListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrPartListDTO
     * @param loginUser
     * @return List
     */
    public List findPartList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrPartListDTO maEqMstrPartListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT												");
        query.append("       '' seqNo,										");
        query.append("       '' isDelCheck,									");
        query.append("       x.equip_id 			equipId,				");
        query.append("       x.eqpart_id 			eqPartId,				");
        query.append("       (SELECT part_no								");
        query.append("          FROM TAPARTS								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND part_id = x.part_id) partNo,			");
        query.append("       (SELECT description||', '||pt_size				");
        query.append("          FROM TAPARTS								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND part_id = x.part_id) partDesc,			");
        query.append("       x.consist_qty			consistQty,				");
        query.append("       (SELECT description							");
        query.append("          FROM TAEQASMB								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND eqasmb_id = x.eqasmb_id) eqAsmbDesc,	");
        query.append("       x.use_qty 				useQty,					");
        query.append("       x.issue_time 			issueTime,				");
        query.append("       TO_CHAR(TO_DATE (x.issue_first_date,'yyyy-mm-dd'),'yyyy-mm-dd') 	issueFirstDate,	");
        query.append("       TO_CHAR(TO_DATE (x.issue_last_date,'yyyy-mm-dd'),'yyyy-mm-dd') 	issueLastDate,	");
        query.append("       x.tot_maint_price 		totMaintPrice			");
        query.append("FROM   TAEQPART x										");
        query.append("WHERE 1=1												");
        query.append(this.getWhere(maEqMstrCommonDTO,maEqMstrPartListDTO,loginUser));
        query.append("ORDER BY x.eqpart_id									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrPartListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePartList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEQPART						");
    	query.append("WHERE  eqpart_id 		= '"+id+"'			");
    	query.append("  AND  comp_no		= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrPartListDTO maEqMstrPartListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maEqMstrPartListDTO.getEqPartId()))
        {
            query.getAndQuery("x.eqpart_id", maEqMstrPartListDTO.getEqPartId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}