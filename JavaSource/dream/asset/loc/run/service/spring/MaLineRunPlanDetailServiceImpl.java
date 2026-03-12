package dream.asset.loc.run.service.spring;

import dream.asset.loc.run.dao.MaLineRunPlanDetailDAO;
import dream.asset.loc.run.dto.MaLineRunPlanDetailDTO;
import dream.asset.loc.run.service.MaLineRunPlanDetailService;

/**
 * 라인가동계획 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maLineRunPlanDetailServiceTarget"
 * @spring.txbn id="maLineRunPlanDetailService"
 * @spring.property name="maLineRunPlanDetailDAO" ref="maLineRunPlanDetailDAO"
 */
public class MaLineRunPlanDetailServiceImpl implements MaLineRunPlanDetailService
{
    private MaLineRunPlanDetailDAO maLineRunPlanDetailDAO = null;
    
    public MaLineRunPlanDetailDAO getMaLineRunPlanDetailDAO() 
    {
		return maLineRunPlanDetailDAO;
	}

	public void setMaLineRunPlanDetailDAO(MaLineRunPlanDetailDAO maLineRunPlanDetailDAO) 
	{
		this.maLineRunPlanDetailDAO = maLineRunPlanDetailDAO;
	}

	public MaLineRunPlanDetailDTO findDetail(String compNo, String lnWrkTimeId)throws Exception
    {
        return maLineRunPlanDetailDAO.findDetail(compNo, lnWrkTimeId);
    }
    
	public int insertDetail(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO) throws Exception
    {        
        return maLineRunPlanDetailDAO.insertDetail(maLineRunPlanDetailDTO);
    }
	
	public int updateDetail(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO) throws Exception
    {        
        return maLineRunPlanDetailDAO.updateDetail(maLineRunPlanDetailDTO);
    }
	
	public String validLineRunPlan(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO) throws Exception
    {
        return maLineRunPlanDetailDAO.validLineRunPlan(maLineRunPlanDetailDTO);
    }
}
