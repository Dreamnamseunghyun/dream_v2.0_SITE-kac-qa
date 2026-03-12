package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.MaEqToolMstrWoListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoListDTO;

/**
 * 측정기기이력 목록 dao
 * @author  euna0207
 * @version $Id: MaEqToolMstrWoListDAO.java,v 1.0 2015/12/02 09:14:12 euna0207 Exp $
 * @since   1.0
 * @spring.bean id="maEqToolMstrWoListDAOTarget"
 * @spring.txbn id="maEqToolMstrWoListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqToolMstrWoListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqToolMstrWoListDAO
{
    /**
     * grid find
     * @author  euna0207
     * @version $Id: MaEqToolMstrWoListDAO.java,v 1.0 2015/12/02 09:14:12 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqToolMstrWoListDTO
     * @param loginUser
     * @return List
     */
    public List findSpecList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqToolMstrWoListDTO maEqToolMstrWoListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT														");
        query.append("		'' 								AS IsDelCheck 			");
        query.append("		,'' 							AS SeqNo				");
        query.append("		,x.rep_date 					AS repDate				");
//        query.getDate("x.rep_date", "repDate"									);
        query.append("		,x.voucher_no 					AS voucherNo			");
        query.append("		,x.rep_detail 					AS repDetail			");
        query.append("		,x.rep_vendor 					AS repVendor			");
        query.append("		,x.rep_amt 						AS repAmt				");
        query.append("		,x.account_code					AS accountCode			");
        query.append("		,x.remark 						AS remark				");
        query.append("		,x.eqtoolwohist_id 				AS eqToolWoHistId		");
        query.append("FROM TAEQTOOLWOHIST	x										");
        query.append("WHERE 1=1														");
        query.append(this.getWhere(maEqMstrCommonDTO,maEqToolMstrWoListDTO,loginUser));
        query.append("ORDER BY x.rep_date desc										");
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author euna0207
     * @version $Id: MaEqToolMstrWoListDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEQTOOLWOHIST x						");
    	query.append("WHERE  x.eqtoolwohist_id 		= '"+id+"'			");
    	query.append("  AND  x.comp_no				= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqToolMstrWoListDTO maEqToolMstrWoListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        if (!"".equals(maEqToolMstrWoListDTO.getEqToolWoHistId()))
        {
            query.getAndQuery("x.eqtoolwohist_id", maEqToolMstrWoListDTO.getEqToolWoHistId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}