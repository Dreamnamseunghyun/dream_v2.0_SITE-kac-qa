package dream.asset.categ.list.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.categ.list.dao.MaEqCtgPartDetailDAO;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgPartDetailDTO;

/**
 * 설비종류별 부품 상세 dao
 * @author  kim21017
 * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqCtgPartDetailDAOTarget"
 * @spring.txbn id="maEqCtgPartDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqCtgPartDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqCtgPartDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param eqCtgPartId
     * @param compNo
     * @return
     */
    public MaEqCtgPartDetailDTO findDetail(String eqCtgId, String eqCtgPartId, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT															");
        query.append("		x.eqctg_id									eqctgId,		");
        query.append("		x.eq_ctg_part_id							eqCtgPartId,	");
        query.append("		x.part_id									partId,			");
        query.append("		(SELECT part_no												");
        query.append("		   FROM TAPARTS												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND part_id = x.part_id)				partNo,			");
        query.append("		(SELECT description+', '+pt_size							");
        query.append("		   FROM TAPARTS												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND part_id = x.part_id)				partDesc,		");
        query.append("		x.eq_ctg_asmb_id							eqCtgAsmbId,	");
        query.append("		(SELECT description											");
        query.append("		   FROM TAEQCTGASMB											");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND eq_ctg_asmb_id = x.eq_ctg_asmb_id)	eqCtgAsmbDesc,	");
        query.append("		x.use_qty									useQty,			");
        query.append("       x.is_use									isUse,			");
        query.append("       x.ord_no									ordNo			");
        query.append("FROM   TAEQCTGPART x												");
        query.append("WHERE	 1=1														");
        query.append("  AND	 x.eq_ctg_part_id 	= ?										");
        query.append("  AND  x.comp_no			= ?										");

        Object[] objects = new Object[] {
        		eqCtgPartId,
        		compNo
    	};
        MaEqCtgPartDetailDTO maEqCtgPartDetailDTO = 
        		(MaEqCtgPartDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqCtgPartDetailDTO()));
        
        return maEqCtgPartDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int updateDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEQCTGPART SET		");
    	query.append("	part_id				= ?,	");
    	query.append("	use_qty				= ?,	");
    	query.append("	eq_ctg_asmb_id		= ?,	");
    	query.append("	ord_no				= ?,	");
    	query.append("	is_use				= ?		");
    	query.append("WHERE eq_ctg_part_id	= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maEqCtgPartDetailDTO.getPartId(),
    			maEqCtgPartDetailDTO.getUseQty(),
    			maEqCtgPartDetailDTO.getEqCtgAsmbId(),
    			maEqCtgPartDetailDTO.getOrdNo(),
    			maEqCtgPartDetailDTO.getIsUse(),
    			maEqCtgPartDetailDTO.getEqCtgPartId(),
    			maEqCatalogCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int insertDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEQCTGPART						");
    	query.append("	(comp_no,				eq_ctg_part_id,		");
    	query.append("	 eqctg_id,				part_id,			");
    	query.append("	 eq_ctg_asmb_id,		use_qty,			");
    	query.append("	 is_use,				ord_no				");
    	query.append("	)	VALUES									");
    	query.append("	(?,				?,							");
    	query.append("	 ?,				?,							");
    	query.append("	 ?,				?,							");
    	query.append("	 ?,				?							");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			maEqCatalogCommonDTO.getCompNo(),
    			maEqCtgPartDetailDTO.getEqCtgPartId(),
    			maEqCatalogCommonDTO.getEqCtgId(),
    			maEqCtgPartDetailDTO.getPartId(),
    			maEqCtgPartDetailDTO.getEqCtgAsmbId(),
    			maEqCtgPartDetailDTO.getUseQty(),
    			maEqCtgPartDetailDTO.getIsUse(),
    			maEqCtgPartDetailDTO.getOrdNo()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int updateEqAsmbDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
        int rtnValue = 0;
    	
    	query.append("INSERT INTO TAEQPART(                                  ");
    	query.append("    comp_no                                            ");
    	query.append("    ,eqpart_id                                         ");
    	query.append("    ,eq_ctg_part_id                                    ");
    	query.append("    ,eq_ctg_asmb_id                                    ");
    	query.append("    ,equip_id                                          ");
    	query.append("    ,part_id                                           ");
    	query.append("    ,consist_qty                                       ");
    	query.append(")                                                      ");
    	query.append("select  aa.comp_no                                     ");
    	query.append("         ,SQAEQPART_ID.nextval                         ");
    	query.append("         ,aa.eq_ctg_part_id                            ");
    	query.append("         ,aa.eq_ctg_asmb_id                            ");
    	query.append("         ,bb.equip_id                                  ");
    	query.append("         ,aa.part_id                                   ");
    	query.append("         ,aa.use_qty                                   ");
    	query.append("from TAEQCTGPART aa inner join taequipment bb          ");
    	query.append("                            on aa.comp_no = bb.comp_no and aa.eqctg_id = bb.eqctg_id ");
    	query.append("where 1=1                                                                ");
    	query.append("    and aa.comp_no = ?                                                   ");
    	query.append("    and aa.eq_ctg_part_id = ?                                            ");
    	query.append("    and not exists (select 1 from TAEQPART kk                            ");
    	query.append("                          where aa.comp_no = kk.comp_no                  ");
    	query.append("                              and aa.eq_ctg_part_id = kk.eq_ctg_part_id  ");
    	query.append("                        )                                                ");

    	
    	Object[] objects = new Object[] {
    			maEqCatalogCommonDTO.getCompNo()
    			,maEqCtgPartDetailDTO.getEqCtgPartId()
    	};
    	rtnValue =   getJdbcTemplate().update(query.toString(), objects);
    	
    	query.setClear();
    	query.append("                           ");
    	query.append("update TAEQPART set        ");
    	query.append("    part_id = ?            ");
    	query.append("   ,consist_qty = ?        ");
    	query.append("where comp_no =  ?         ");
    	query.append("    and eq_ctg_part_id = ? ");
    	
    	objects = new Object[] {
    			maEqCtgPartDetailDTO.getPartId()
    			,maEqCtgPartDetailDTO.getUseQty()
    			,maEqCatalogCommonDTO.getCompNo()
    			,maEqCtgPartDetailDTO.getEqCtgPartId()
    	};
    	
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
        
    }
}