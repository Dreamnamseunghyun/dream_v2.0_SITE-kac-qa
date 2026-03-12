package dream.asset.list.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.list.dao.MaEqMstrSpecDetailDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrSpecDetailDTO;

/**
 * 설비제원(스펙) 상세 dao
 * @author  kim21017
 * @version $Id: MaEqMstrSpecDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrSpecDetailDAOTarget"
 * @spring.txbn id="maEqMstrSpecDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrSpecDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqMstrSpecDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrSpecDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param compNo
     * @return
     */
    public MaEqMstrSpecDetailDTO findDetail(String equipId, String eqSpecId, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT										");
        query.append("       x.equip_id			equipId,			");
        query.append("       x.eqspec_id		eqSpecId,			");
        query.append("       x.categ			categ,				");
        query.append("       x.prompt			prompt,				");
        query.append("       x.response			response,			");
        query.append("       x.uom				uom,				");
        query.append("       x.ord_no			ordNo				");
        query.append("FROM   TAEQSPEC x								");
        query.append("WHERE	 x.eqspec_id 		= '"+eqSpecId+"'	");
        query.append("  AND  x.comp_no			= '"+compNo+"'		");
    
        MaEqMstrSpecDetailDTO maEqMstrSpecDetailDTO = 
        		(MaEqMstrSpecDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaEqMstrSpecDetailDTO()));
        
        return maEqMstrSpecDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrSpecDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrSpecDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqMstrSpecDetailDTO maEqMstrSpecDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEQSPEC SET			");
    	query.append("	categ				= ?,	");
    	query.append("	prompt				= ?,	");
    	query.append("	response			= ?,	");
    	query.append("	uom					= ?,	");
    	query.append("	ord_no				= ?		");
    	query.append("WHERE eqspec_id		= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maEqMstrSpecDetailDTO.getCateg(),
    			maEqMstrSpecDetailDTO.getPrompt(),
    			maEqMstrSpecDetailDTO.getResponse(),
    			maEqMstrSpecDetailDTO.getUom(),
    			maEqMstrSpecDetailDTO.getOrdNo(),
    			maEqMstrSpecDetailDTO.getEqSpecId(),
    			maEqMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrSpecDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrSpecDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqMstrSpecDetailDTO maEqMstrSpecDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEQSPEC				");
    	query.append("	(comp_no,		eqspec_id,		");
    	query.append("	 equip_id,		categ,			");
    	query.append("	 prompt,		response,		");
    	query.append("	 uom,			ord_no			");
    	query.append("	)	VALUES						");
    	query.append("	(?,				?,				");
    	query.append("	 ?,				?,				");
    	query.append("	 ?,				?,				");
    	query.append("	 ?,				?				");
    	query.append("	)								");
    	
    	Object[] objects = new Object[] {
    			maEqMstrCommonDTO.getCompNo(),
    			maEqMstrSpecDetailDTO.getEqSpecId(),
    			maEqMstrCommonDTO.getEquipId(),
    			maEqMstrSpecDetailDTO.getCateg(),
    			maEqMstrSpecDetailDTO.getPrompt(),
    			maEqMstrSpecDetailDTO.getResponse(),
    			maEqMstrSpecDetailDTO.getUom(),
    			maEqMstrSpecDetailDTO.getOrdNo()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}