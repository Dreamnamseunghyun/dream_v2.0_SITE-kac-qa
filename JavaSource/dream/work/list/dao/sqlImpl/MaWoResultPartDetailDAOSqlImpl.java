package dream.work.list.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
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
public class MaWoResultPartDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoResultPartDetailDAO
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
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	String compNo = user.getCompNo();

        query.append("SELECT												");
        query.append("       x.wkor_id 						wkOrId,			");
        query.append("       x.wopart_id 					woPartId,		");
        query.append("       x.part_id 						partId,			");
        query.append("       (SELECT part_no								");
        query.append("          FROM TAPARTS								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND part_id = x.part_id) 	partNo,			");
        query.append("       (SELECT description+', '+pt_size				");
        query.append("          FROM TAPARTS								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND part_id = x.part_id) 	partDesc,		");
        query.append("       x.wcode_id 					wcodeId,		");
        query.append("       (SELECT wname									");
        query.append("          FROM TAWAREHOUSE							");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND wcode_id = x.wcode_id) wcodeDesc,		");
        query.append("       (SELECT stock_qty								");
        query.append("          FROM TAPTSTOCK								");
        query.append("         WHERE comp_no = x.comp_no					");
        query.append("           AND wcode_id = x.wcode_id					");
        query.append("           AND part_grade = x.part_grade              ");
        query.append("           AND part_id = x.part_id)	stockQty,		");
        query.append("       x.use_qty 						useQty,			");
        query.append("       x.remark 						remark,			");
        query.append("		x.part_grade					partGrade,		");
        query.append("		dbo.SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"')	partGradeDesc");
        query.append("FROM   TAWOPARTS x									");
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
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAWOPARTS SET				");
    	query.append("	part_id					= ?,	");
    	query.append("	use_qty					= ?,	");
    	query.append("	wcode_id				= ?,	");
    	query.append("	part_grade				= ?,	");
    	query.append("	remark					= ?		");
    	query.append("WHERE wopart_id		= ?			");
    	query.append("  AND comp_no			= ?			");
    	
    	Object[] objects = new Object[] {
    			maWoResultPartDetailDTO.getPartId(),
    			maWoResultPartDetailDTO.getUseQty(),
    			maWoResultPartDetailDTO.getWcodeId(),
    			maWoResultPartDetailDTO.getPartGrade(),
    			maWoResultPartDetailDTO.getRemark(),
    			maWoResultPartDetailDTO.getWoPartId(),
    			maWoResultMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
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
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAWOPARTS							");
    	query.append("	(comp_no,		wopart_id,					");
    	query.append("	 wkor_id,		part_id,					");
    	query.append("	 wcode_id,		use_qty,					");
    	query.append("	 unit_price,	tot_price,					");
    	query.append("	 remark,		part_grade					");
    	query.append("	)	VALUES									");
    	query.append("	(?,				?,							");
    	query.append("	 ?,				?,							");
    	query.append("	 ?,				?,							");
    	query.append("	 (SELECT ISNULL(last_price,0) FROM TAPARTS		");
    	query.append("	  WHERE comp_no = ?							");
    	query.append("	    AND part_id = ?),						");
    	query.append("	 (SELECT ISNULL(last_price,0) FROM TAPARTS		");
    	query.append("	  WHERE comp_no = ?							");
    	query.append("	    AND part_id = ?)*ISNULL(?,0),				");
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
    			maWoResultPartDetailDTO.getPartGrade()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * 재고확인
     */
    public String getStockQty(MaWoResultPartDetailDTO maWoResultPartDetailDTO, User loginUser){
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("SELECT stock_qty			");
    	query.append("FROM TAPTSTOCK			");
    	query.append("WHERE 1=1					");
    	query.getAndQuery("comp_no", loginUser.getCompNo());
    	query.getAndQuery("wcode_id", maWoResultPartDetailDTO.getWcodeId());
    	query.getAndQuery("part_id", maWoResultPartDetailDTO.getPartId());
    	
    	return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
	@Override
	public String getRecStockQty(String partId, String wcodeId, String charg, User loginUser) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getStockQty(String partId, String wcodeId, String charg, User loginUser) {
		// TODO Auto-generated method stub
		return null;
	}
}