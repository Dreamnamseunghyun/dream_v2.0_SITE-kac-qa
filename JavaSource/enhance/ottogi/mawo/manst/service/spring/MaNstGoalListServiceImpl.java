package enhance.ottogi.mawo.manst.service.spring;

import java.util.List;

import enhance.ottogi.mawo.manst.dao.MaNstGoalListDAO;
import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;
import enhance.ottogi.mawo.manst.service.MaNstGoalListService;

/**
 * 무정지목표율 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaNstGoalListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maNstGoalListServiceTarget"
 * @spring.txbn id="maNstGoalListService"
 * @spring.property name="maNstGoalListDAO" ref="maNstGoalListDAO"
 */
public class MaNstGoalListServiceImpl implements MaNstGoalListService
{
    private MaNstGoalListDAO maNstGoalListDAO = null;

    public MaNstGoalListDAO getMaNstGoalListDAO() {
		return maNstGoalListDAO;
	}

	public void setMaNstGoalListDAO(MaNstGoalListDAO maNstGoalListDAO) {
		this.maNstGoalListDAO = maNstGoalListDAO;
	}

	public List findNstGoalList(MaNstGoalCommonDTO maNstGoalCommonDTO)
    {      
        List list =  maNstGoalListDAO.findNstGoalList(maNstGoalCommonDTO);
        return list;
    }
	
	public int deleteNstGoal(String[] deleteRows, MaNstGoalCommonDTO maNstGoalCommonDTO) throws Exception{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maNstGoalListDAO.deleteNstGoal(id,maNstGoalCommonDTO);
            }
        return result;
    }
}

