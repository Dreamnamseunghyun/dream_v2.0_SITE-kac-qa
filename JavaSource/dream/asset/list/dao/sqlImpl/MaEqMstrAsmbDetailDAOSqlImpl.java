package dream.asset.list.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.list.dao.MaEqMstrAsmbDetailDAO;
import dream.asset.list.dto.MaEqMstrAsmbDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 설비부위 상세 dao
 * @author  kim21017
 * @version $Id: MaEqMstrAsmbDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrAsmbDetailDAOTarget"
 * @spring.txbn id="maEqMstrAsmbDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrAsmbDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqMstrAsmbDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqAsmbId
     * @param compNo
     * @return
     */
    public MaEqMstrAsmbDetailDTO findDetail(String equipId, String eqAsmbId, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT										");
        query.append("       x.equip_id			equipId,			");
        query.append("       x.eqasmb_id		eqAsmbId,			");
        query.append("       x.description		eqAsmbDesc,			");
        query.append("       x.is_eqtype_asmb	isEqTypeAsmb,		");
        query.append("       x.is_use			isUse,				");
        query.append("       x.ord_no			ordNo				");
        query.append("FROM   TAEQASMB x								");
        query.append("WHERE	 1=1									");
        query.append("  and	 x.eqasmb_id 		= ?					");
        query.append("  AND  x.comp_no			= ?					");

    	Object[] objects = new Object[] {
    			eqAsmbId,
    			compNo
    	};
    
        MaEqMstrAsmbDetailDTO maEqMstrAsmbDetailDTO = 
        		(MaEqMstrAsmbDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqMstrAsmbDetailDTO()));
        
        return maEqMstrAsmbDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrAsmbDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqMstrAsmbDetailDTO maEqMstrAsmbDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEQASMB SET			");
    	query.append("	description			= ?,	");
    	query.append("	is_use				= ?,	");
    	query.append("	ord_no				= ?		");
    	query.append("WHERE eqasmb_id		= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maEqMstrAsmbDetailDTO.getEqAsmbDesc(),
    			maEqMstrAsmbDetailDTO.getIsUse(),
    			maEqMstrAsmbDetailDTO.getOrdNo(),
    			maEqMstrAsmbDetailDTO.getEqAsmbId(),
    			maEqMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrAsmbDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqMstrAsmbDetailDTO maEqMstrAsmbDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEQASMB				");
    	query.append("	(comp_no,		eqasmb_id,		");
    	query.append("	 equip_id,		description,	");
    	query.append("	 is_use,		ord_no			");
    	query.append("	)	VALUES						");
    	query.append("	(?,				?,				");
    	query.append("	 ?,				?,				");
    	query.append("	 ?,				?				");
    	query.append("	)								");
    	
    	Object[] objects = new Object[] {
    			maEqMstrCommonDTO.getCompNo(),
    			maEqMstrAsmbDetailDTO.getEqAsmbId(),
    			maEqMstrCommonDTO.getEquipId(),
    			maEqMstrAsmbDetailDTO.getEqAsmbDesc(),
    			maEqMstrAsmbDetailDTO.getIsUse(),
    			maEqMstrAsmbDetailDTO.getOrdNo()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}