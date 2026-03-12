package dream.asset.list.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.list.dao.MaEqToolMstrWoDetailDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoDetailDTO;

/**
 * 측정기기이력 상세 dao
 * @author  euna0207
 * @version $Id: MaEqToolMstrWoDetailDAO.java,v 1.0 2015/12/04 08:10:27 euna0207 Exp $
 * @since   1.0
 * @spring.bean id="maEqToolMstrWoDetailDAOTarget"
 * @spring.txbn id="maEqToolMstrWoDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqToolMstrWoDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqToolMstrWoDetailDAO
{
    /**
     * detail find
     * @author euna0207
     * @version $Id: MaEqToolMstrWoDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqtoolhistId
     * @param compNo
     * @return
     */
    public MaEqToolMstrWoDetailDTO findDetail(String equipId, String compNo, String eqtoolwohistId)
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
        query.append("AND	x.equip_id 				= '"+equipId+"'					");
        query.append("AND	x.comp_no				= '"+compNo+"'					");
        query.append("AND	x.eqtoolwohist_id		= '"+eqtoolwohistId+"'			");

        
        MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO = 
        		(MaEqToolMstrWoDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaEqToolMstrWoDetailDTO()));
        
        return maEqToolMstrWoDetailDTO;
    }
    /**
     * detail update
     * @author euna0207
     * @version $Id: MaEqToolMstrWoDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrWoDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAEQTOOLWOHIST SET					");
        query.append("	rep_date 			= ?					");
        query.append("	,voucher_no			= ?					");
        query.append("	,rep_detail 		= ?					");
        query.append("	,rep_vendor 		= ?					");
        query.append("	,rep_amt 			= ?					");
        query.append("	,account_code 		= ?					");
        query.append("	,remark	 			= ?					");
    	query.append("WHERE equip_id		= ?					");
    	query.append("  AND comp_no			= ?					");
    	query.append("  AND eqtoolwohist_id	= ?					");
    	
    	Object[] objects = new Object[] {
    			maEqToolMstrWoDetailDTO.getRepDate()
    			,maEqToolMstrWoDetailDTO.getVoucherNo()
    			,maEqToolMstrWoDetailDTO.getRepDetail()
    			,maEqToolMstrWoDetailDTO.getRepVendor()
    			,maEqToolMstrWoDetailDTO.getRepAmt()
    			,maEqToolMstrWoDetailDTO.getAccountCode()
    			,maEqToolMstrWoDetailDTO.getRemark()
    			,maEqMstrCommonDTO.getEquipId()
    			,maEqMstrCommonDTO.getCompNo()
    			,maEqToolMstrWoDetailDTO.getEqToolWoHistId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author euna0207
     * @version $Id: MaEqToolMstrWoDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrWoDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQTOOLWOHIST			");
    	query.append("	(comp_no,			rep_date,		");
    	query.append("	 voucher_no,		rep_detail,		");
    	query.append("	 rep_vendor,		rep_amt,		");
    	query.append("	 account_code,		remark,			");
    	query.append("	 equip_id, 			eqtoolwohist_id	");
    	query.append("	)VALUES								");
    	query.append("	(?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?					");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			maEqMstrCommonDTO.getCompNo()
    			,maEqToolMstrWoDetailDTO.getRepDate()
    			,maEqToolMstrWoDetailDTO.getVoucherNo()
    			,maEqToolMstrWoDetailDTO.getRepDetail()
    			,maEqToolMstrWoDetailDTO.getRepVendor()
    			,maEqToolMstrWoDetailDTO.getRepAmt()
    			,maEqToolMstrWoDetailDTO.getAccountCode()
    			,maEqToolMstrWoDetailDTO.getRemark()
    			,maEqMstrCommonDTO.getEquipId()
    			,maEqToolMstrWoDetailDTO.getEqToolWoHistId()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}