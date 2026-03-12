package enhance.dymos.mapt.mastckgoal.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.mapt.mastckgoal.dao.MaMonthStockGoalListDAO;
import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalCommonDTO;

/**
 * 월별재고목표 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maMonthStockGoalListDAOTarget"
 * @spring.txbn id="maMonthStockGoalListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMonthStockGoalListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMonthStockGoalListDAO
{
    /**
     * grid find
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMonthStockGoalCommonDTO
     * @return List
     */
    public List findList(MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT ''                                       seqNo,				");
        query.append("       ''                                       isDelCheck,			");
        query.append("       x.plant                                  plantId,				");
        query.append("       dbo.SFAPLANTTODESC(x.comp_no, x.plant) plantDesc,	            ");
        query.append("       SUBSTRING(yyyymm,1,4)+'-'+SUBSTRING(yyyymm,5,2) yyyymm,		");
        query.append("       x.wcode_id                               wcodeId,				");
        query.append("       (SELECT wname                                   				");
        query.append("          FROM TAWAREHOUSE                                   			");
        query.append("         WHERE comp_no = x.comp_no									");
        query.append("           AND wcode_id = x.wcode_id)           wcodeDesc,			");
        query.append("       x.stock_plan_amt 							plantAmt,			");
        query.append("       x.remark 									remark				");
        query.append("FROM   TAPTMSTOCKPLAN x                                               ");
    	query.append("WHERE  x.comp_no = '"+maMonthStockGoalCommonDTO.getCompNo()+"'");
        query.append(this.getWhere(maMonthStockGoalCommonDTO));
    	query.append("ORDER  BY x.yyyymm, x.plant, x.wcode_id                               ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMonthStockGoalCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(maMonthStockGoalCommonDTO.getWcodeId())&&!"".equals(maMonthStockGoalCommonDTO.getYyyymm()))
        {
            query.getAndQuery("x.wcode_id", maMonthStockGoalCommonDTO.getWcodeId());
            query.getAndQuery("x.yyyymm", maMonthStockGoalCommonDTO.getYyyymm());
            return query.toString();
        }
        //일자
        query.getAndDateQuery("x.yyyymm", maMonthStockGoalCommonDTO.getFilterStartDate(), maMonthStockGoalCommonDTO.getFilterEndDate());
        // 공장 
        query.getPlantCdQuery("x.plant", maMonthStockGoalCommonDTO.getFilterPlantId(), maMonthStockGoalCommonDTO.getFilterPlantDesc(),  maMonthStockGoalCommonDTO.getCompNo());
        
        //창고
        if(!"".equals(maMonthStockGoalCommonDTO.getFilterWcodeId())){
        	query.getAndQuery("x.wcode_id", maMonthStockGoalCommonDTO.getFilterWcodeId());
        }else if(!"".equals(maMonthStockGoalCommonDTO.getFilterWcodeDesc())){
        	String wcode = "";
        	if(maMonthStockGoalCommonDTO.getFilterWcodeDesc().indexOf("=")!= -1){
        		wcode = "= '"+maMonthStockGoalCommonDTO.getFilterWcodeDesc()+"'";
        	}else{
        		wcode = "like '%"+maMonthStockGoalCommonDTO.getFilterWcodeDesc()+"%'";
        	}
        	
        	query.append("AND x.wcode_id IN (SELECT a.wcode_id				");
        	query.append("					FROM TAWAREHOUSE a				");
        	query.append("					WHERE a.comp_no = '"+maMonthStockGoalCommonDTO.getCompNo()+"'");
        	query.append("					AND a.wname "+wcode);
        	query.append("					)								");
        }
        return query.toString();
    }

    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param id
     * @return
     */
    public int deleteList(String compNo, String wcodeId, String yyyymm)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAPTMSTOCKPLAN                                       ");
        query.append("WHERE  comp_no      = ?                                     ");
        query.append("  AND  wcode_id     = ?                                     ");
        query.append("  AND  yyyymm       = ?                                     ");
        
        Object[] objects = new Object[] {
                compNo,
                wcodeId,
                yyyymm.replaceAll("-", "")
                };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}