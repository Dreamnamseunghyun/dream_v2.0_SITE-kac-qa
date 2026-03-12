package dream.work.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.list.dao.MaWoResultPartDetailDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultPartDetailDTO;

/**
 * 작업결과-투입자재 상세 dao
 * @author  kim21017
 * @version $Id: MaWoResultPartDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoResultPartDetailDAOTarget"
 * @spring.txbn id="maWoResultPartDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoResultPartDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoResultPartDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoResultPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param woPartId
     * @param compNo
     * @return
     */
    public MaWoResultPartDetailDTO findDetail(String wkOrId, String woPartId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	String compNo = user.getCompNo();

        query.append("SELECT												");
        query.append("       x.wkor_id 						wkOrId,			");
        query.append("       x.wopart_id 					woPartId,		");
        query.append("       x.part_id 						partId,			");
        query.append("       y.part_no     partNo,            				");
        query.append("       y.description||', '||y.pt_size   partDesc,   	");
        query.append("       (SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = y.comp_no                         ");
        query.append("         AND   pt.part_id = (SELECT aa.p_part_id FROM TAPARTS aa WHERE aa.part_id = y.part_id)  ");
        query.append("       )              AS parentPart,                            ");
        query.append("       x.wcode_id 					wcodeId,		");
        query.append("		(SELECT wcode                             		");
        query.append("      FROM TAWAREHOUSE                          		");
        query.append("      WHERE comp_no = x.comp_no                   	");
        query.append("      AND wcode_id = x.wcode_id) wcode,      			");
        query.append("       (SELECT wname									");
        query.append("          FROM TAWAREHOUSE							");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND wcode_id = x.wcode_id) wcodeDesc,		");
        query.append("     NVL((SELECT  SUM(stock_qty)                     	");
        query.append("			FROM TAPTSTOCK                            	");
        query.append("			WHERE 1=1                                   ");
        query.append("  		AND  comp_no = x.comp_no					");
        query.append("  		AND  wcode_id = x.wcode_id					");
        query.append("  		AND  part_id = x.part_id					");
        query.append("			GROUP BY comp_no, wcode_id,part_id),0)    stockQty,                              		");
        query.append("       x.use_qty 						useQty,			");
        query.append("       x.remark 						remark,			");
        query.append("		 x.part_grade					partGrade,		");
        query.append("       y.is_serial_part isSerialPart,        			");
        query.append("		 SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"')	partGradeDesc,");
        query.append("		 x.charg					    charg,		    ");
        query.append("		 x.charg					    chargDesc,	    ");
        query.append("		 x.bwart_code					bwartCode,		");
        query.append("		 SFACODE_TO_DESC(x.bwart_code,'BWART_CODE','SYS','','"+user.getLangId()+"')	bwartCodeDesc");
        query.append("FROM   TAWOPARTS x  INNER JOIN TAPARTS Y ON x.comp_no = y.comp_no AND x.part_id = y.part_id    ");
        query.append("WHERE	 x.wopart_id 		= '"+woPartId+"'			");
        query.append("  AND  x.comp_no			= '"+compNo+"'				");
    
        MaWoResultPartDetailDTO maWoResultPartDetailDTO = 
        		(MaWoResultPartDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaWoResultPartDetailDTO()));
        
        return maWoResultPartDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultPartDetailDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int updateDetail(MaWoResultPartDetailDTO maWoResultPartDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAWOPARTS SET				");
    	query.append("	part_id					= ?,	");
    	query.append("	use_qty					= ?,	");
    	query.append("	wcode_id				= ?,	");
    	query.append("	part_grade				= ?,	");
    	query.append("	remark					= ?,	");
    	query.append("	charg					= ?,	");
    	query.append("	bwart_code          	= ?		");
    	query.append("WHERE wopart_id		= ?			");
    	query.append("  AND comp_no			= ?			");
    	
    	Object[] objects = new Object[] {
    			maWoResultPartDetailDTO.getPartId(),
    			maWoResultPartDetailDTO.getUseQty(),
    			maWoResultPartDetailDTO.getWcodeId(),
    			maWoResultPartDetailDTO.getPartGrade(),
    			maWoResultPartDetailDTO.getRemark(),
    			maWoResultPartDetailDTO.getCharg(),
    			maWoResultPartDetailDTO.getBwartCode(),
    			maWoResultPartDetailDTO.getWoPartId(),
    			maWoResultMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaWoResultPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultPartDetailDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int insertDetail(MaWoResultPartDetailDTO maWoResultPartDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAWOPARTS							");
    	query.append("	(comp_no,		wopart_id,					");
    	query.append("	 wkor_id,		part_id,					");
    	query.append("	 wcode_id,		use_qty,					");
    	query.append("	 unit_price,	tot_price,					");
    	query.append("	 remark,		part_grade,					");
    	query.append("	 charg,		    bwart_code					");
    	query.append("	)	VALUES									");
    	query.append("	(?,				?,							");
    	query.append("	 ?,				?,							");
    	query.append("	 ?,				?,							");
    	query.append("	 (SELECT NVL(last_price,0) FROM TAPARTS		");
    	query.append("	  WHERE comp_no = ?							");
    	query.append("	    AND part_id = ?),						");
    	query.append("	 (SELECT NVL(last_price,0) FROM TAPARTS		");
    	query.append("	  WHERE comp_no = ?							");
    	query.append("	    AND part_id = ?)*NVL(?,0),				");
    	query.append("	 ?,				?,							");
    	query.append("	 ?,				?							");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrCommonDTO.getCompNo(),
    			maWoResultPartDetailDTO.getWoPartId(),
    			maWoResultMstrCommonDTO.getWkOrId(),
    			maWoResultPartDetailDTO.getPartId(),
    			maWoResultPartDetailDTO.getWcodeId(),
    			maWoResultPartDetailDTO.getUseQty(),
    			maWoResultMstrCommonDTO.getCompNo(),
    			maWoResultPartDetailDTO.getPartId(),
    			maWoResultMstrCommonDTO.getCompNo(),
    			maWoResultPartDetailDTO.getPartId(),
    			maWoResultPartDetailDTO.getUseQty(),
    			maWoResultPartDetailDTO.getRemark(),
    			maWoResultPartDetailDTO.getPartGrade(),
    			maWoResultPartDetailDTO.getCharg(),
    			maWoResultPartDetailDTO.getBwartCode()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * 재고확인
     */
    public String getStockQty(String partId, String wcodeId, String charg, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT  NVL(SUM(stock_qty), 0)			");
    	query.append("FROM TAPTSTOCK							");
    	query.append("WHERE 1=1									");
    	query.getAndQuery("comp_no", loginUser.getCompNo());
    	query.getAndQuery("wcode_id", wcodeId);
    	query.getAndQuery("part_id", partId);
    	query.getAndQuery("charg", charg);

    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
	@Override
	public String getRecStockQty(String partId, String wcodeId, String charg, User loginUser) 
	{
		QueryBuffer query = new QueryBuffer();
    	
		query.append("SELECT NVL(SUM(1), 0)					");
		query.append("FROM   TARECPTSTOCK x					");
		query.append("WHERE  1 = 1							");
		query.append("  AND  recptstock_status = 'R'		");
    	query.getAndQuery("comp_no", loginUser.getCompNo());
    	query.getAndQuery("wcode_id", wcodeId);
    	query.getAndQuery("part_id", partId);

    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
	}
}