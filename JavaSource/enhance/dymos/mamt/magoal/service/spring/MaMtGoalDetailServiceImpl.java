package enhance.dymos.mamt.magoal.service.spring;

import common.bean.User;
import enhance.dymos.mamt.magoal.dao.MaMtGoalDetailDAO;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;
import enhance.dymos.mamt.magoal.dto.MaMtGoalDetailDTO;
import enhance.dymos.mamt.magoal.service.MaMtGoalDetailService;


/**
 * 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maMtGoalDetailServiceTarget"
 * @spring.txbn id="maMtGoalDetailService"
 * @spring.property name="maMtGoalDetailDAO" ref="maMtGoalDetailDAO"
 */
public class MaMtGoalDetailServiceImpl implements MaMtGoalDetailService
{
    private MaMtGoalDetailDAO maMtGoalDetailDAO = null;


    public MaMtGoalDetailDAO getMaMtGoalDetailDAO() 
    {
		return maMtGoalDetailDAO;
	}

	public void setMaMtGoalDetailDAO(MaMtGoalDetailDAO maMtGoalDetailDAO) 
	{
		this.maMtGoalDetailDAO = maMtGoalDetailDAO;
	}

	public MaMtGoalDetailDTO findDetail(MaMtGoalCommonDTO maMtGoalCommonDTO, User loginUser)
    {	    
        return maMtGoalDetailDAO.findDetail(maMtGoalCommonDTO, loginUser);
    }

	public int insertDetail(MaMtGoalDetailDTO maMtGoalDetailDTO, User loginUser) throws Exception
    {        
        return maMtGoalDetailDAO.insertDetail(maMtGoalDetailDTO, loginUser);
    }
	
	public int updateDetail(MaMtGoalDetailDTO maMtGoalDetailDTO, User loginUser) throws Exception
    {        
        return maMtGoalDetailDAO.updateDetail(maMtGoalDetailDTO, loginUser);
    }
}
