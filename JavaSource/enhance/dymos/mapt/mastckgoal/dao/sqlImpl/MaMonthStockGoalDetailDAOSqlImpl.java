package enhance.dymos.mapt.mastckgoal.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.dymos.mapt.mastckgoal.dao.MaMonthStockGoalDetailDAO;
import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalDetailDTO;

/**
 * 월별재고목표 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maMonthStockGoalDetailDAOTarget"
 * @spring.txbn id="maMonthStockGoalDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMonthStockGoalDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMonthStockGoalDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param wcodeId
     * @param yyyymm
     * @return
     */
    public MaMonthStockGoalDetailDTO findDetail(String compNo, String wcodeId, String yyyymm)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT																");
        query.append("       x.plant								plantId,				");
        query.append("       dbo.SFAPLANTTODESC(x.comp_no, x.plant) plantDesc,	                ");
        query.append("       x.stock_plan_amt						planAmt,				");
        query.append("       x.wcode_id								wcodeId,				");
        query.append("       (SELECT a.wname												");
        query.append("          FROM TAWAREHOUSE a											");
        query.append("         WHERE a.comp_no = x.comp_no									");
        query.append("           AND a.wcode_id = x.wcode_id)		wcodeDesc,				");
        query.append("       x.yyyymm								yyyymm, 				");
        query.append("       x.remark								remark					");
        query.append("FROM   TAPTMSTOCKPLAN x												");
        query.append("WHERE  x.comp_no      = '"+compNo+"'									");
        query.append("  AND  x.wcode_id 	= '"+wcodeId+"'									");
        query.append("  AND  x.yyyymm 		= '"+yyyymm+"'									");
    
        MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO = 
        		(MaMonthStockGoalDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaMonthStockGoalDetailDTO()));
        
        return maMonthStockGoalDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailDTO
     * @return
     */
    public int insertDetail(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAPTMSTOCKPLAN(								");
    	query.append("   comp_no,      plant,    wcode_id,   yyyymm,			");
    	query.append("   stock_plan_amt,     remark						 	    ");
    	query.append(")VALUES(							                        ");
    	query.append("	 ?,			   ?,		   ?,		    ?,              ");
    	query.append("	 ?,			   ?							            ");
    	query.append(")													        ");
    	
    	Object[] objects = new Object[] {
    			maMonthStockGoalDetailDTO.getCompNo(),
    			maMonthStockGoalDetailDTO.getPlantId(),
    			maMonthStockGoalDetailDTO.getWcodeId(),
    			maMonthStockGoalDetailDTO.getYyyymm(),
    			maMonthStockGoalDetailDTO.getPlanAmt(),
    			maMonthStockGoalDetailDTO.getRemark()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailDTO
     * @return
     */
    public int updateDetail(MaMonthStockGoalDetailDTO  maMonthStockGoalDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAPTMSTOCKPLAN SET	            ");
    	query.append("	     plant          = ?,	        ");
        query.append("       stock_plan_amt = ?,            ");
        query.append("       remark         = ?             ");
    	query.append("WHERE  comp_no        = ?	            ");
    	query.append("  AND  wcode_id   = ?	                ");
    	query.append("  AND  yyyymm     = ?	                ");
    	
    	Object[] objects = new Object[] {
                maMonthStockGoalDetailDTO.getPlantId(),
                maMonthStockGoalDetailDTO.getPlanAmt(),
                maMonthStockGoalDetailDTO.getRemark(),
                maMonthStockGoalDetailDTO.getCompNo(),
                maMonthStockGoalDetailDTO.getWcodeId(),
                maMonthStockGoalDetailDTO.getYyyymm()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailDTO
     * @return
     */
    public String validMonthStockGoal(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO)
    {
        
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(*)                                           				");
        query.append("FROM   TAPTMSTOCKPLAN x                                        			");
        query.append("WHERE  x.comp_no   = '" + maMonthStockGoalDetailDTO.getCompNo()   + "'	");
        query.append("  AND  x.wcode_id= '" + maMonthStockGoalDetailDTO.getWcodeId()+ "'		");
        query.append("  AND  x.yyyymm= '" + maMonthStockGoalDetailDTO.getYyyymm()+ "'			");
        
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    
    }
}