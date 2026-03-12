package enhance.dymos.mapt.mastckgoal.service.spring;

import enhance.dymos.mapt.mastckgoal.dao.MaMonthStockGoalDetailDAO;
import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalDetailDTO;
import enhance.dymos.mapt.mastckgoal.service.MaMonthStockGoalDetailService;

/**
 * 월별재고목표 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maMonthStockGoalDetailServiceTarget"
 * @spring.txbn id="maMonthStockGoalDetailService"
 * @spring.property name="maMonthStockGoalDetailDAO" ref="maMonthStockGoalDetailDAO"
 */
public class MaMonthStockGoalDetailServiceImpl implements MaMonthStockGoalDetailService
{
    private MaMonthStockGoalDetailDAO maMonthStockGoalDetailDAO = null;
    
    public MaMonthStockGoalDetailDAO getMaMonthStockGoalDetailDAO() 
    {
		return maMonthStockGoalDetailDAO;
	}

	public void setMaMonthStockGoalDetailDAO(MaMonthStockGoalDetailDAO maMonthStockGoalDetailDAO) 
	{
		this.maMonthStockGoalDetailDAO = maMonthStockGoalDetailDAO;
	}

	public MaMonthStockGoalDetailDTO findDetail(String compNo, String wcodeId, String yyyymm)throws Exception
    {
        return maMonthStockGoalDetailDAO.findDetail(compNo, wcodeId, yyyymm);
    }
    
	public int insertDetail(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO) throws Exception
    {        
        return maMonthStockGoalDetailDAO.insertDetail(maMonthStockGoalDetailDTO);
    }
	
	public int updateDetail(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO) throws Exception
    {        
        return maMonthStockGoalDetailDAO.updateDetail(maMonthStockGoalDetailDTO);
    }
	
	public String validMonthStockGoal(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO) throws Exception
    {
        return maMonthStockGoalDetailDAO.validMonthStockGoal(maMonthStockGoalDetailDTO);
    }
}
