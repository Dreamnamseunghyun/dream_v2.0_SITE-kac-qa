package enhance.dymos.mapt.mastckgoal.service;

import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalDetailDTO;

/**
 * 월별재고목표 - 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface MaMonthStockGoalDetailService
{    
    /**
     * detail find
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param wcodeId
     * @param yyyymm
     * @return
     * @throws Exception
     */
    public MaMonthStockGoalDetailDTO findDetail(String compNo, String wcodeId, String yyyymm)throws Exception;
    
    /**
     * detail insert
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO) throws Exception;
    
    /**
     * detail update
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO) throws Exception;
    
    /**
     * valid 
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maMonthStockGoalDetailDTO
     * @return
     * @throws Exception
     */
    public String validMonthStockGoal(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO) throws Exception;
}
