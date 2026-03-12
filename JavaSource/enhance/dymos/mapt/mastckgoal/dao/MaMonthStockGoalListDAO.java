package enhance.dymos.mapt.mastckgoal.dao;

import java.util.List;

import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalCommonDTO;

/**
 * 월별재고목표 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaMonthStockGoalListDAO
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
    public List findList(MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO);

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
    public int deleteList(String compNo, String wcodeId, String yyyymm);
}