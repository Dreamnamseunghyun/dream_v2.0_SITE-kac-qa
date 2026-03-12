package dream.part.adj.stktake.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.part.adj.stktake.dao.PartAdjStkTakeItemDetailDAO;
import dream.part.adj.stktake.dto.PartAdjStkTakeItemDetailDTO;
import dream.part.adj.stktake.dto.PartAdjStkTakeCommonDTO;
import dream.part.adj.stktake.dto.PartAdjStkTakeListDTO;

/**
 * 구매신청 item 상세 dao
 * @author  kim21017
 * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="partAdjStkTakeItemDetailDAOTarget"
 * @spring.txbn id="partAdjStkTakeItemDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class PartAdjStkTakeItemDetailDAOSqlImpl extends BaseJdbcDaoSupportOra implements PartAdjStkTakeItemDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param partAdjStkTakeListDTO
     * @param partAdjStkTakeCommonDTO
     * @return
     */
    public PartAdjStkTakeItemDetailDTO findDetail(PartAdjStkTakeListDTO partAdjStkTakeListDTO, PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = partAdjStkTakeCommonDTO.getCompNo();
        
        query.append("SELECT												");
        query.append("       x.ptstktakeitem_id			AS ptStkTakeItemId,			");
        query.append("       x.ptstktakelist_id			AS ptStkTakeListId,			");
        query.append("       (SELECT z.ptstktake_status FROM TAPTSTKTAKELIST z WHERE x.ptstktakelist_id= z.ptstktakelist_id)ptStkTakeStatus,		");
        query.append("       x.part_id			AS partId,			");
        query.append("       y.part_no  		AS partNo,                          ");
        query.append("        SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"') partGradeDesc,                      ");
        query.append("       y.description  		AS partDesc,                          ");
        query.append("       x.part_grade			AS partGrade,			");
        query.append("       x.stock_qty			AS sstockQty,			");
        query.append("       x.real_qty			AS realQty,			");
        query.append("       x.gap_qty			AS gapQty,			");
        query.append("       x.remark			AS remark			");
        query.append("FROM TAPTSTKTAKEITEM x, TAPARTS y										");
        query.append("WHERE x.part_id=y.part_id									");
        query.append("AND   x.comp_no=y.comp_no									");
        query.append("AND x.comp_no = '"+compNo+"'						");
        query.getAndQuery("x.ptstktakelist_id", partAdjStkTakeCommonDTO.getPtStkTakeListId());
        query.getAndQuery("x.ptstktakeitem_id", partAdjStkTakeListDTO.getPtStkTakeItemId());
    
        PartAdjStkTakeItemDetailDTO partAdjStkTakeItemDetailDTO1 = 
        		(PartAdjStkTakeItemDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new PartAdjStkTakeItemDetailDTO()));
        
        return partAdjStkTakeItemDetailDTO1;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param partAdjStkTakeItemDetailDTO
     * @param partAdjStkTakeCommonDTO
     * @return
     */
    public int updateDetail(PartAdjStkTakeItemDetailDTO partAdjStkTakeItemDetailDTO, PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAPTSTKTAKEITEM SET	    ");
    	query.append("	part_id					= ?	,	");
    	query.append("	part_grade				= ?	,	");
    	query.append("	real_qty				= ?	,	");
    	query.append("	remark					= ?		");
    	query.append("WHERE ptstktakelist_id 		= ?		");
    	query.append("  AND ptstktakeitem_id		= ? 	");
    	query.append("  AND comp_no				= ? 	");
    	
    	Object[] objects = new Object[] {
    			partAdjStkTakeItemDetailDTO.getPartId(),
    			partAdjStkTakeItemDetailDTO.getPartGrade(),
    			partAdjStkTakeItemDetailDTO.getRealQty(),
    			partAdjStkTakeItemDetailDTO.getRemark(),
    			partAdjStkTakeCommonDTO.getPtStkTakeListId(),
    			partAdjStkTakeItemDetailDTO.getPtStkTakeItemId(),
    			partAdjStkTakeCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param partAdjStkTakeItemDetailDTO
     * @param partAdjStkTakeCommonDTO
     * @return
     */
    public int insertDetail(PartAdjStkTakeItemDetailDTO partAdjStkTakeItemDetailDTO, PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAPTSTKTAKEITEM (								");
    	query.append("	comp_no,		ptstktakeitem_id,	ptstktakelist_id,		");
    	query.append("	part_id,	    part_grade,		    real_qty,		");
    	query.append("	remark   		");
    	query.append("	)	VALUES				(							");
    	query.append("	?,				?,					?,				");
    	query.append("	?,				?,					?,				");
    	query.append("	?													");
    	query.append("	)													");
    	
    	Object[] objects = new Object[] {
    			partAdjStkTakeCommonDTO.getCompNo(),
    			partAdjStkTakeItemDetailDTO.getPtStkTakeItemId(),
    			partAdjStkTakeCommonDTO.getPtStkTakeListId(),
    			partAdjStkTakeItemDetailDTO.getPartId(),
    			partAdjStkTakeItemDetailDTO.getPartGrade(),
    			partAdjStkTakeItemDetailDTO.getRealQty(),
    			partAdjStkTakeItemDetailDTO.getRemark()
    			
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }

	public int insertGap(PartAdjStkTakeItemDetailDTO partAdjStkTakeItemDetailDTO,PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO) {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAPTSTKTAKEITEM x SET                		");
    	query.append("    x.stock_qty                    =        NVL((SELECT a.stock_qty                                     		");
    	query.append("                                                            FROM TAPTSTOCK a                                           		");
    	query.append("                                                            WHERE a.part_id = x.part_id                                		");
    	query.append("                                                            AND a.part_grade = x.part_grade AND a.comp_no =x.comp_no AND a.wcode_id = (SELECT z.wcode_id FROM TAPTSTKTAKELIST z WHERE x.ptstktakelist_id=z.ptstktakelist_id)),0)   ,    		");
    	query.append("    x.gap_qty                = x.real_qty -  NVL((SELECT a.stock_qty                                     		");
    	query.append("                                                            FROM TAPTSTOCK a                                           		");
    	query.append("                                                            WHERE a.part_id = x.part_id                                		");
    	query.append("                                                            AND a.part_grade = x.part_grade AND a.comp_no =x.comp_no AND a.wcode_id = (SELECT z.wcode_id FROM TAPTSTKTAKELIST z WHERE x.ptstktakelist_id=z.ptstktakelist_id)),0)       		");
    	query.append("WHERE x.ptstktakeitem_id         = ?     		");


    	
    	Object[] objects = new Object[] {
    			partAdjStkTakeItemDetailDTO.getPtStkTakeItemId()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
	}
    
    
}