package dream.asset.categ.list.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.categ.list.dao.MaEqCtgAsmbDetailDAO;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgAsmbDetailDTO;

/**
 * 설비종류별 작업부위 상세 dao
 * @author  kim21017
 * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqCtgAsmbDetailDAOTarget"
 * @spring.txbn id="maEqCtgAsmbDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqCtgAsmbDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqCtgAsmbDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param eqCtgAsmbId
     * @param compNo
     * @return
     */
    public MaEqCtgAsmbDetailDTO findDetail(String eqCtgId, String eqCtgAsmbId, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT													");
        query.append("       x.eqctg_id			eqctgId,						");
        query.append("       x.eq_ctg_asmb_id	eqCtgAsmbId,					");
        query.append("       x.description		eqCtgAsmbDesc,					");
        query.append("       x.remark			remark,							");
        query.append("       x.is_use			isUse,							");
        query.append("       x.ord_no			ordNo							");
        query.append("FROM   TAEQCTGASMB x										");
        query.append("WHERE	 1=1												");
        query.append("  AND	 x.eq_ctg_asmb_id 	= ?								");
        query.append("  AND  x.comp_no			= ?								");
    
        Object[] objects = new Object[] {
        		eqCtgAsmbId,
        		compNo
    	};
        MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO = 
        		(MaEqCtgAsmbDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqCtgAsmbDetailDTO()));
        
        return maEqCtgAsmbDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgAsmbDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int updateDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEQCTGASMB SET		");
    	query.append("	description			= ?,	");
    	query.append("	remark				= ?,	");
    	query.append("	is_use				= ?,	");
    	query.append("	ord_no				= ?		");
    	query.append("WHERE eq_ctg_asmb_id	= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maEqCtgAsmbDetailDTO.getEqCtgAsmbDesc(),
    			maEqCtgAsmbDetailDTO.getRemark(),
    			maEqCtgAsmbDetailDTO.getIsUse(),
    			maEqCtgAsmbDetailDTO.getOrdNo(),
    			maEqCtgAsmbDetailDTO.getEqCtgAsmbId(),
    			maEqCatalogCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgAsmbDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int updateEqAsmbDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue = 0;
    	
    	query.append("INSERT INTO TAEQASMB(                                  ");
    	query.append("    comp_no                                            ");
    	query.append("    ,eqasmb_id                                         ");
    	query.append("    ,equip_id                                          ");
    	query.append("    ,eq_ctg_asmb_id                                    ");
    	query.append("    ,eqctg_id                                          ");
    	query.append("    ,is_eqtype_asmb                                    ");
    	query.append("    ,description                                       ");
    	query.append("    ,is_use                                            ");
    	query.append("    ,ord_no                                            ");
    	query.append(")                                                      ");
    	query.append("select  aa.comp_no                                     ");
    	query.append("         ,SQAEQASMB_ID.nextval                         ");
    	query.append("         ,bb.equip_id                                  ");
    	query.append("         ,aa.eq_ctg_asmb_id                            ");
    	query.append("         ,aa.eqctg_id                                  ");
    	query.append("         ,'Y'                                          ");
    	query.append("         ,aa.description                               ");
    	query.append("         ,aa.is_use                                    ");
    	query.append("         ,aa.ord_no                                    ");
    	query.append("from TAEQCTGASMB aa inner join taequipment bb          ");
    	query.append("                            on aa.comp_no = bb.comp_no and aa.eqctg_id = bb.eqctg_id ");
    	query.append("where 1=1                                                                            ");
    	query.append("    and aa.comp_no = ?                                                               ");
    	query.append("    and aa.eq_ctg_asmb_id = ?                                                        ");
    	query.append("    and not exists (select 1 from taeqasmb kk                                        ");
    	query.append("                          where aa.comp_no = kk.comp_no                              ");
    	query.append("                              and aa.eq_ctg_asmb_id = kk.eq_ctg_asmb_id              ");
    	query.append("                        )                                                            ");

    	
    	Object[] objects = new Object[] {
    			maEqCatalogCommonDTO.getCompNo()
    			,maEqCtgAsmbDetailDTO.getEqCtgAsmbId()
    			
    	};
    	
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	query.setClear();
    	query.append("                           ");
    	query.append("update TAEQASMB set        ");
    	query.append("   is_use = ?              ");
    	query.append("   ,description = ?        ");
    	query.append("where comp_no =  ?         ");
    	query.append("    and eq_ctg_asmb_id = ? ");
    	
    	objects = new Object[] {
    			maEqCtgAsmbDetailDTO.getIsUse()
    			,maEqCtgAsmbDetailDTO.getEqCtgAsmbDesc()
    			,maEqCatalogCommonDTO.getCompNo()
    			,maEqCtgAsmbDetailDTO.getEqCtgAsmbId()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    	
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgAsmbDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int insertDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEQCTGASMB				");
    	query.append("	(comp_no,		eq_ctg_asmb_id,		");
    	query.append("	 eqctg_id,		description,		");
    	query.append("	 ord_no,		is_use,				");
    	query.append("	 remark								");
    	query.append("	)	VALUES							");
    	query.append("	(?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?									");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			maEqCatalogCommonDTO.getCompNo(),
    			maEqCtgAsmbDetailDTO.getEqCtgAsmbId(),
    			maEqCatalogCommonDTO.getEqCtgId(),
    			maEqCtgAsmbDetailDTO.getEqCtgAsmbDesc(),
    			maEqCtgAsmbDetailDTO.getOrdNo(),
    			maEqCtgAsmbDetailDTO.getIsUse(),
    			maEqCtgAsmbDetailDTO.getRemark()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}