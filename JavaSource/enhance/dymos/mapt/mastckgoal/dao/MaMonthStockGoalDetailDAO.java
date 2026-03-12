package enhance.dymos.mapt.mastckgoal.dao;

import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalDetailDTO;

/**
 * 월별재고목표 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 */
public interface MaMonthStockGoalDetailDAO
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
    public MaMonthStockGoalDetailDTO findDetail(String compNo, String wcodeId, String yyyymm);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailDTO
     * @return
     */
    public int insertDetail(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailDTO
     * @return
     */
    public int updateDetail(MaMonthStockGoalDetailDTO  maMonthStockGoalDetailDTO);
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailDTO
     * @return
     */
    public String validMonthStockGoal(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO);
}