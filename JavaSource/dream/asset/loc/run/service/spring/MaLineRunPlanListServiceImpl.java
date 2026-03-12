package dream.asset.loc.run.service.spring;

import java.util.List;

import dream.asset.loc.run.dao.MaLineRunPlanListDAO;
import dream.asset.loc.run.dto.MaLineRunPlanCommonDTO;
import dream.asset.loc.run.service.MaLineRunPlanListService;

/**
 * 라인가동계획 - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maLineRunPlanListServiceTarget"
 * @spring.txbn id="maLineRunPlanListService"
 * @spring.property name="maLineRunPlanListDAO" ref="maLineRunPlanListDAO"
 */
public class MaLineRunPlanListServiceImpl implements MaLineRunPlanListService
{
    private MaLineRunPlanListDAO maLineRunPlanListDAO = null;

    public MaLineRunPlanListDAO getMaLineRunPlanListDAO() 
    {
		return maLineRunPlanListDAO;
	}

	public void setMaLineRunPlanListDAO(MaLineRunPlanListDAO maLineRunPlanListDAO) 
	{
		this.maLineRunPlanListDAO = maLineRunPlanListDAO;
	}

	public List findList(MaLineRunPlanCommonDTO maLineRunPlanCommonDTO)
    {      
        return maLineRunPlanListDAO.findList(maLineRunPlanCommonDTO);
    }

	public int deleteList(String compNo, String[] deleteRows) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))	
            for(String id : deleteRows)
            {
                result = result + maLineRunPlanListDAO.deleteList(compNo, id);
            }
        
        return result;
    }
}

