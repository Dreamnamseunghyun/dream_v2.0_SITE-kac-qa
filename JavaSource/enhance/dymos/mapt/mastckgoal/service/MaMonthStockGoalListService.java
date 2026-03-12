package enhance.dymos.mapt.mastckgoal.service;

import java.util.List;

import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalCommonDTO;

/**
 * 월별재고목표 - 목록 service
 * @author kim21017
 * @version $Id: $
 * @since   1.0
 */
public interface MaMonthStockGoalListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param maMonthStockGoalCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO);    
   
    /**
     * delete List
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param deleteRows
     * @param deleteRowsExt
     * @return
     * @throws Exception
     */
    public int deleteList(String compNo, String[] deleteRows, String[] deleteRowsExt) throws Exception;
}
