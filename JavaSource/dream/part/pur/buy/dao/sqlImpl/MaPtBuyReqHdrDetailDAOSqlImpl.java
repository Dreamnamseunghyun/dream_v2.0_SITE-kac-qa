package dream.part.pur.buy.dao.sqlImpl;

import java.util.List;

import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.part.pur.buy.dao.MaPtBuyReqHdrDetailDAO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrDetailDTO;

/**
 * 구매신청 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaPtBuyReqHdrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maPtBuyReqHdrDetailDAOTarget"
 * @spring.txbn id="maPtBuyReqHdrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtBuyReqHdrDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtBuyReqHdrDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaPtBuyReqHdrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqHdrCommonDTO
     * @return
     */
    public MaPtBuyReqHdrDetailDTO findDetail(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                   								");
        query.append("       x.ptprlist_id AS ptPrListId,					");
        query.append("       x.ptprlist_no AS ptPrListNo,					");
        query.append("       x.description AS ptPrListDesc,					");
        query.append("       x.vendor_id AS vendorId,						");
        query.append("       (SELECT description 							");
        query.append("          FROM TAVENDOR a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.vendor_id = x.vendor_id) vendorDesc,	");
        query.append("       x.ptprlist_status AS ptPrListStatusId,			");
        query.append("		dbo.SFACODE_TO_DESC(x.ptprlist_status,'PTPRLIST_STATUS','SYS','','"+user.getLangId()+"') ptPrListStatusDesc,	");
        query.append("       x.dept_id AS deptId,							");
        query.append("       (SELECT description 							");
        query.append("          FROM TADEPT a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.dept_id = x.dept_id) deptDesc,		");
        query.append("       x.user_id AS userId,							");
        query.append("       (SELECT user_name 								");
        query.append("          FROM TAUSER a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.user_id = x.user_id) userDesc,		");
        query.append("		x.req_date AS reqDate,							");
        query.append("		x.remark AS remark								");
        query.append("FROM   TAPTPRLIST x        							");
        query.append("WHERE  x.comp_no = '"+maPtBuyReqHdrCommonDTO.getCompNo()+"' 	");
        query.append("  AND  x.ptprlist_id = '"+maPtBuyReqHdrCommonDTO.getPtPrListId()+"'");
    
        MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO = 
        		(MaPtBuyReqHdrDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPtBuyReqHdrDetailDTO()));
        
        return maPtBuyReqHdrDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaPtBuyReqHdrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqHdrDetailDTO
     * @return
     */
    public int insertDetail(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAPTPRLIST							");
    	query.append("	(comp_no,		ptprlist_id,	ptprlist_no,	");
    	query.append("	 description,	ptprlist_status,dept_id,		");
    	query.append("	 vendor_id,		req_date,		remark,			");
    	query.append("	 user_id										");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?												");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			maPtBuyReqHdrDetailDTO.getCompNo(),
    			maPtBuyReqHdrDetailDTO.getPtPrListId(),
    			maPtBuyReqHdrDetailDTO.getPtPrListNo(),
    			maPtBuyReqHdrDetailDTO.getPtPrListDesc(),
    			maPtBuyReqHdrDetailDTO.getPtPrListStatusId(),
    			maPtBuyReqHdrDetailDTO.getDeptId(),
    			maPtBuyReqHdrDetailDTO.getVendorId(),
    			maPtBuyReqHdrDetailDTO.getReqDate(),
    			maPtBuyReqHdrDetailDTO.getRemark(),
    			maPtBuyReqHdrDetailDTO.getUserId()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaPtBuyReqHdrDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqHdrDetailDTO
     * @return
     */
    public int updateDetail(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAPTPRLIST SET			");
    	query.append("	description			= ?,	");
    	query.append("	dept_id				= ?,	");
    	query.append("	user_id				= ?,	");
    	query.append("	vendor_id			= ?,	");
    	query.append("	req_date			= ?,	");
    	query.append("	remark				= ?		");
    	query.append("WHERE ptprlist_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			maPtBuyReqHdrDetailDTO.getPtPrListDesc(),
    			maPtBuyReqHdrDetailDTO.getDeptId(),
    			maPtBuyReqHdrDetailDTO.getUserId(),
    			maPtBuyReqHdrDetailDTO.getVendorId(),
    			maPtBuyReqHdrDetailDTO.getReqDate(),
    			maPtBuyReqHdrDetailDTO.getRemark(),
    			maPtBuyReqHdrDetailDTO.getPtPrListId(),
    			maPtBuyReqHdrDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: MaPtBuyReqHdrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqHdrDetailDTO
     * @return
     */
    public int confirmDetail(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAPTPRLIST SET			");
    	query.append("	ptprlist_status		= ?,	");
    	query.append("	req_date			= ?		");
    	query.append("WHERE ptprlist_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			"W",
    			maPtBuyReqHdrDetailDTO.getReqDate(),
    			maPtBuyReqHdrDetailDTO.getPtPrListId(),
    			maPtBuyReqHdrDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    public int insertPoList(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	String pocreateAfterPrcomp = MwareConfig.getPocreateAfterPrcomp();
    	
    	String status = "P";
    	if (!"Y".equals(pocreateAfterPrcomp)) {
    		status = "W";
		}
    	query.append("INSERT INTO TAPTPOLIST (                                  ");
    	query.append("  comp_no,   polist_id,    polist_no,    polist_status,   ");
    	query.append("  dept_id,   vendor_id,    po_date,      part_id,         ");
    	query.append("  part_grade,req_qty,      po_qty,       rec_qty, 	    ");
    	query.append("	unit_price,tot_price,    remark,       ptpritem_id,     ");
    	query.append("	wcode_id,  is_fcrec_yn							        ");
    	query.append(")															");
    	query.append("  SELECT ?, NEXT VALUE FOR SQAPOLIST_ID,  				");
    	query.append("  	   CONVERT(NVARCHAR,(SELECT CURRENT_VALUE FROM SYS.SEQUENCES WHERE name='SQAPOLIST_ID')), ?,  ");
    	query.append("		   ?, ?,             ?,            x.part_id,		");
    	query.append("		   'B',x.rec_qty,    								");
    	if ("Y".equals(pocreateAfterPrcomp)) {
        	query.append("		    x.rec_qty,   									");
    	}else{
        	query.append("		    0,   											");
    	}
    	
    	query.append("		    0,			");
    	query.append("		   (SELECT a.last_price 							");
    	query.append("			FROM TAPARTS a 									");
    	query.append("			WHERE a.comp_no = x.comp_no						");
    	query.append("			AND   a.part_id = x.part_id),					");
    	query.append("		   (SELECT a.last_price*x.rec_qty 					");
    	query.append("			FROM TAPARTS a 									");
    	query.append("			WHERE a.comp_no = x.comp_no						");
    	query.append("			AND   a.part_id = x.part_id),					");
    	query.append("			x.remark,										");
    	query.append("			x.ptpritem_id,									");
    	query.append("			(SELECT a.wcode_id								");
    	query.append("			FROM TADEPT a									");
    	query.append("			WHERE a.comp_no = x.comp_no						");
    	query.getAndQuery("a.dept_id", user.getDeptId());
    	query.append("			),?												");
    	query.append("	FROM TAPTPRITEM x										");
    	query.append("	WHERE 1=1												");
    	query.getAndQuery("x.comp_no", maPtBuyReqHdrDetailDTO.getCompNo());
    	query.getAndQuery("x.ptprlist_id", maPtBuyReqHdrDetailDTO.getPtPrListId());
    	
    	Object[] objects = new Object[] {
    			maPtBuyReqHdrDetailDTO.getCompNo(),
    			status,
    			maPtBuyReqHdrDetailDTO.getDeptId(),
    			maPtBuyReqHdrDetailDTO.getVendorId(),
    			maPtBuyReqHdrDetailDTO.getReqDate(),
    			"N"
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * detail check
     * @author kim21017
     * @version $Id: MaPtBuyReqHdrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqHdrDetailDTO
     * @return
     */
    public String checkDetail(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("SELECT count(ISNULL(rec_qty,0))			");
    	query.append("FROM TAPTPRITEM						");
    	query.append("WHERE comp_no 		= '"+maPtBuyReqHdrDetailDTO.getCompNo()+"'");
    	query.getAndQuery("ptprlist_id", maPtBuyReqHdrDetailDTO.getPtPrListId());
    	query.append("AND (rec_qty <=0 OR rec_qty is null)	");
    	
    	return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    public List findReportPtDetail(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO) {

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = maPtBuyReqHdrDetailDTO.getUserLang();
		
        query.append("SELECT ptprlist_no ptNo,																									");
        query.append("		(SELECT description																									");
        query.append("			FROM TADEPT																										");
        query.append("			WHERE comp_no = x.comp_no																						");
        query.append("			AND dept_id = x.dept_id) deptDesc,																				");
        query.append("		x.description 			ptBuyReqTitle,																				");
        query.append("		(SELECT user_name																									");
        query.append("			FROM TAUSER																										");
        query.append("			WHERE comp_no = x.comp_no																						");
        query.append("			AND user_id = x.user_id) empName,																				");
        query.append("		(SELECT SUM((ISNULL(a.unit_price,0)*a.rec_qty))																		");
        query.append("			FROM TAPTPRITEM a																								");
        query.append("			WHERE a.comp_no = x.comp_no																						");
        query.append("			AND a.ptprlist_id = x.ptprlist_id) totalPrice,																	");
        query.append("		CONVERT(VARCHAR(7), CONVERT(DATE, x.req_date), 111) yyyymm,															");
        query.append("		CONVERT(VARCHAR, CONVERT(DATE, x.req_date), 23) yyyymmdd,															");
        query.append("		RIGHT(CONVERT(VARCHAR, getdate(), 103), 8) mmyyyy,																	");
        query.append("		CONVERT(VARCHAR, GETDATE(), 23) +' '+ LEFT(CONVERT(VARCHAR, GETDATE(), 108),5) TODAY,								");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='ptReqBuyList' AND key_type='LABEL') ptReqBuyList,	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='number' AND key_type='LABEL') no,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='title' AND key_type='LABEL') title,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='ptBuyReqTitle' AND key_type='LABEL') ptBuyReqTitle1,	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='requestDate' AND key_type='LABEL') requestDate,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNo' AND key_type='LABEL') partNo,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') partNameSize,	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='model' AND key_type='LABEL') model,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='uom' AND key_type='LABEL') uom,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='reqQty' AND key_type='LABEL') reqQty,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='stockQty' AND key_type='LABEL') STOCKQTY,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='maxSaftyQty' AND key_type='LABEL') maxSaftyQty,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='minSaftyQty' AND key_type='LABEL') minSaftyQty,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='price' AND key_type='LABEL') price,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') remark,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='seqNo' AND key_type='LABEL') seqNo					");
        query.append("FROM TAPTPRLIST x																											");
        query.append("WHERE 1=1																													");
        query.getAndQuery("x.comp_no", maPtBuyReqHdrDetailDTO.getCompNo());
        query.getAndQuery("x.ptprlist_id", maPtBuyReqHdrDetailDTO.getPtPrListId());

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    public List findReportPartList(MaPtBuyReqHdrDetailDTO maPtBuyReqHdrDetailDTO) {

		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("SELECT											");
		query.append("		ROW_NUMBER() OVER (ORDER BY ptpritem_id) seqNum,	");
		query.append("		(SELECT part_no 							");
		query.append("		   FROM TAPARTS								");
		query.append("		WHERE comp_no = x.comp_no					");
		query.append("		AND part_id = x.part_id) partNum,			");
		
		query.append("		CASE x.part_id WHEN '' THEN x.description ELSE	");
		query.append("		(SELECT description+', '+pt_size			");
		query.append("		   FROM TAPARTS								");
		query.append("		WHERE comp_no = x.comp_no					");
		query.append("		AND part_id = x.part_id) END ptNameSize,	");
		
		query.append("		(SELECT model 								");
		query.append("		   FROM TAPARTS								");
		query.append("		WHERE comp_no = x.comp_no					");
		query.append("		AND part_id = x.part_id) ptmodel,			");
		
		query.append("		(SELECT uom 								");
		query.append("		   FROM TAPARTS								");
		query.append("		WHERE comp_no = x.comp_no					");
		query.append("		AND part_id = x.part_id) uomea,				");
		query.append("		x.rec_qty recQty,							");
		query.append("		x.remark reqRemark,							");
		query.append("		(SELECT ISNULL(SUM(a.stock_qty),0)			");
		query.append("			FROM TAPTSTOCK a						");
		query.append("			WHERE a.comp_no = x.comp_no				");
		query.append("			AND a.part_id = x.part_id ) reqStockQty,");
		query.append("		(SELECT ISNULL(SUM(a.max_safty_qty),0)		");
		query.append("			FROM taptsaftystock a					");
		query.append("			WHERE a.comp_no = x.comp_no				");
		query.append("			AND a.part_id = x.part_id ) reqMaxSaftyQty,	");
		query.append("		(SELECT ISNULL(SUM(a.safty_qty),0)				");
		query.append("			FROM taptsaftystock a					");
		query.append("			WHERE a.comp_no = x.comp_no				");
		query.append("			AND a.part_id = x.part_id ) reqMinSaftyQty,	");
		query.append("		(ISNULL(x.unit_price,0) * x.rec_qty) reqPrice	");
        query.append("FROM TAPTPRITEM x									");
        query.append("WHERE 1=1											");
        query.getAndQuery("x.comp_no", maPtBuyReqHdrDetailDTO.getCompNo());
        query.getAndQuery("x.ptprlist_id", maPtBuyReqHdrDetailDTO.getPtPrListId());
        query.append("ORDER BY ptpritem_id desc 						");
		return getJdbcTemplate().queryForList(query.toString());
	}
}